package cl.duoc.citaMS;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import cl.duoc.citaMS.client.CatalogoClient;
import cl.duoc.citaMS.client.UsuarioClient;
import cl.duoc.citaMS.dto.NutricionistaDTO;
import cl.duoc.citaMS.dto.SolicitudCitaDTO;
import cl.duoc.citaMS.model.Cita;
import cl.duoc.citaMS.repository.CitaRepository;
import cl.duoc.citaMS.service.CitaService;

@ExtendWith(MockitoExtension.class)
class CitaServiceTest {

    @Mock
    private CitaRepository citaRepository;

    @Mock
    private CatalogoClient catalogoClient;

    @Mock
    private UsuarioClient usuarioClient;

    @InjectMocks
    private CitaService citaService;

    private final LocalDate manana = LocalDate.now().plusDays(1);

    private NutricionistaDTO nutricionista() {
        return new NutricionistaDTO(1, "Carolina Fuentes", "Obesidad", "carolina.fuentes@nutrivida.cl",
                "Lunes a domingo", "08:00 a 20:00");
    }

    private LocalDate proximo(DayOfWeek dia) {
        LocalDate fecha = LocalDate.now().plusDays(1);
        while (fecha.getDayOfWeek() != dia) {
            fecha = fecha.plusDays(1);
        }
        return fecha;
    }

    @Test
    void solicitar_conDatosCorrectos_debeQuedarPendiente() {
        when(citaRepository.existsByNutricionistaIdAndFechaAndHoraAndEstadoNot(1, manana, "10:00", "CANCELADA"))
                .thenReturn(false);
        when(catalogoClient.obtenerNutricionista(1)).thenReturn(nutricionista());
        when(citaRepository.save(any(Cita.class))).thenAnswer(i -> i.getArgument(0));

        Cita cita = citaService.solicitar(2, new SolicitudCitaDTO(1, manana, "10:00", "Bajar de peso"));

        assertEquals("PENDIENTE", cita.getEstado());
        assertEquals(2, cita.getPacienteId());
    }

    @Test
    void solicitar_conFechaPasada_debeLanzarError() {
        SolicitudCitaDTO datos = new SolicitudCitaDTO(1, LocalDate.now().minusDays(1), "10:00", "Control");

        Exception e = assertThrows(IllegalArgumentException.class, () -> citaService.solicitar(2, datos));

        assertEquals("La fecha no puede ser anterior a hoy", e.getMessage());
    }

    @Test
    void solicitar_conHorarioOcupado_debeLanzarError() {
        when(catalogoClient.obtenerNutricionista(1)).thenReturn(nutricionista());
        when(citaRepository.existsByNutricionistaIdAndFechaAndHoraAndEstadoNot(1, manana, "10:00", "CANCELADA"))
                .thenReturn(true);

        Exception e = assertThrows(IllegalArgumentException.class,
                () -> citaService.solicitar(2, new SolicitudCitaDTO(1, manana, "10:00", "Control")));

        assertEquals("El nutricionista ya tiene una cita en ese horario", e.getMessage());
    }

    @Test
    void confirmar_porNutricionistaDeOtraAgenda_debeLanzarError() {
        Cita cita = new Cita(5, 2, 1, manana, "10:00", "Control", "PENDIENTE");
        when(citaRepository.findById(5)).thenReturn(Optional.of(cita));
        when(catalogoClient.obtenerNutricionistaPorCorreo("rodrigo.sepulveda@nutrivida.cl"))
                .thenReturn(new NutricionistaDTO(2, "Rodrigo Sepúlveda", "Deportiva", "rodrigo.sepulveda@nutrivida.cl", "Martes a sábado", "09:00 a 14:00"));

        assertThrows(SecurityException.class,
                () -> citaService.confirmar(5, "NUTRICIONISTA", "rodrigo.sepulveda@nutrivida.cl"));
    }

    @Test
    void cancelar_porElPacienteDueno_debeQuedarCancelada() {
        Cita cita = new Cita(5, 2, 1, manana, "10:00", "Control", "CONFIRMADA");
        when(citaRepository.findById(5)).thenReturn(Optional.of(cita));
        when(citaRepository.save(any(Cita.class))).thenAnswer(i -> i.getArgument(0));

        Cita resultado = citaService.cancelar(5, "PACIENTE", 2, "usuario@correo.cl");

        assertEquals("CANCELADA", resultado.getEstado());
    }

    @Test
    void cancelar_porOtroPaciente_debeLanzarError() {
        Cita cita = new Cita(5, 2, 1, manana, "10:00", "Control", "CONFIRMADA");
        when(citaRepository.findById(5)).thenReturn(Optional.of(cita));

        assertThrows(SecurityException.class, () -> citaService.cancelar(5, "PACIENTE", 9, "otro@correo.cl"));
    }

    @Test
    void cancelar_citaQueYaPaso_debeLanzarError() {
        Cita cita = new Cita(5, 2, 1, LocalDate.now().minusDays(2), "10:00", "Control", "CONFIRMADA");
        when(citaRepository.findById(5)).thenReturn(Optional.of(cita));

        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> citaService.cancelar(5, "PACIENTE", 2, "usuario@correo.cl"));
        assertEquals("No se puede cancelar una cita que ya pasó", error.getMessage());
    }

    @Test
    void reprogramar_aLaMismaFechaYHora_debeLanzarError() {
        Cita cita = new Cita(5, 2, 1, manana, "10:00", "Control", "CONFIRMADA");
        when(citaRepository.findById(5)).thenReturn(Optional.of(cita));

        Exception e = assertThrows(IllegalArgumentException.class,
                () -> citaService.reprogramar(5, manana, "10:00", "PACIENTE", 2));

        assertEquals("La cita ya está en esa fecha y hora", e.getMessage());
    }

    @Test
    void reprogramar_aOtroHorarioLibre_debeVolverAPendiente() {
        Cita cita = new Cita(5, 2, 1, manana, "10:00", "Control", "CONFIRMADA");
        when(citaRepository.findById(5)).thenReturn(Optional.of(cita));
        when(catalogoClient.obtenerNutricionista(1)).thenReturn(nutricionista());
        when(citaRepository.existsByNutricionistaIdAndFechaAndHoraAndEstadoNot(1, manana, "11:00", "CANCELADA"))
                .thenReturn(false);
        when(citaRepository.save(any(Cita.class))).thenAnswer(i -> i.getArgument(0));

        Cita resultado = citaService.reprogramar(5, manana, "11:00", "PACIENTE", 2);

        assertEquals("11:00", resultado.getHora());
        assertEquals("PENDIENTE", resultado.getEstado());
    }

    @Test
    void atiendeEseDia_conListaDeDias_soloAceptaEsosDias() {
        assertTrue(citaService.atiendeEseDia("Lunes, miércoles y viernes", proximo(DayOfWeek.WEDNESDAY)));
        assertFalse(citaService.atiendeEseDia("Lunes, miércoles y viernes", proximo(DayOfWeek.TUESDAY)));
        assertFalse(citaService.atiendeEseDia("Lunes, miércoles y viernes", proximo(DayOfWeek.SUNDAY)));
    }

    @Test
    void atiendeEseDia_conRangoDeDias_aceptaLosDiasDelMedio() {
        assertTrue(citaService.atiendeEseDia("Martes a viernes", proximo(DayOfWeek.THURSDAY)));
        assertFalse(citaService.atiendeEseDia("Martes a viernes", proximo(DayOfWeek.MONDAY)));
    }

    @Test
    void solicitar_unDiaQueElNutricionistaNoAtiende_debeLanzarError() {
        NutricionistaDTO carolina = new NutricionistaDTO(1, "Carolina Fuentes", "Obesidad",
                "carolina.fuentes@nutrivida.cl", "Lunes, miércoles y viernes", "09:00 a 17:00");
        when(catalogoClient.obtenerNutricionista(1)).thenReturn(carolina);
        SolicitudCitaDTO datos = new SolicitudCitaDTO(1, proximo(DayOfWeek.SUNDAY), "10:00", "Control");

        Exception e = assertThrows(IllegalArgumentException.class, () -> citaService.solicitar(2, datos));

        assertTrue(e.getMessage().contains("no atiende ese día"));
        verify(citaRepository, never()).save(any());
    }

    @Test
    void solicitar_fueraDelHorarioDeAtencion_debeLanzarError() {
        NutricionistaDTO carolina = new NutricionistaDTO(1, "Carolina Fuentes", "Obesidad",
                "carolina.fuentes@nutrivida.cl", "Lunes a domingo", "09:00 a 17:00");
        when(catalogoClient.obtenerNutricionista(1)).thenReturn(carolina);
        SolicitudCitaDTO datos = new SolicitudCitaDTO(1, manana, "18:00", "Control");

        Exception e = assertThrows(IllegalArgumentException.class, () -> citaService.solicitar(2, datos));

        assertTrue(e.getMessage().startsWith("La hora está fuera del horario"));
    }

    @Test
    void solicitar_cuandoElPacienteYaTieneCitaALaMismaHora_debeLanzarError() {
        when(catalogoClient.obtenerNutricionista(1)).thenReturn(nutricionista());
        when(citaRepository.existsByPacienteIdAndFechaAndHoraAndEstadoNot(2, manana, "10:00", "CANCELADA"))
                .thenReturn(true);
        SolicitudCitaDTO datos = new SolicitudCitaDTO(1, manana, "10:00", "Control");

        Exception e = assertThrows(IllegalArgumentException.class, () -> citaService.solicitar(2, datos));

        assertEquals("Ya tienes otra cita a esa misma fecha y hora", e.getMessage());
    }

    @Test
    void solicitar_conFechaMuyLejana_debeLanzarError() {
        SolicitudCitaDTO datos = new SolicitudCitaDTO(1, LocalDate.now().plusDays(120), "10:00", "Control");

        Exception e = assertThrows(IllegalArgumentException.class, () -> citaService.solicitar(2, datos));

        assertEquals("Solo se pueden pedir citas hasta 90 días hacia adelante", e.getMessage());
    }
}
