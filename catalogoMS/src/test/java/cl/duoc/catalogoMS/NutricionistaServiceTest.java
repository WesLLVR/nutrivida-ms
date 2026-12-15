package cl.duoc.catalogoMS;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import cl.duoc.catalogoMS.model.Nutricionista;
import cl.duoc.catalogoMS.repository.NutricionistaRepository;
import cl.duoc.catalogoMS.service.NutricionistaService;

@ExtendWith(MockitoExtension.class)
class NutricionistaServiceTest {

    @Mock
    private NutricionistaRepository repository;

    @InjectMocks
    private NutricionistaService service;

    private Nutricionista crearNutricionista(String horario) {
        return new Nutricionista(null, "NUT005", "Sofía Paz", "Nutrición infantil", "Lunes a viernes", horario,
                "sofia.paz@nutrivida.cl");
    }

    @Test
    void guardar_conDatosCorrectos_debeGuardarElNutricionista() {
        when(repository.findByCodigo("NUT005")).thenReturn(Optional.empty());
        when(repository.findByCorreo("sofia.paz@nutrivida.cl")).thenReturn(Optional.empty());
        when(repository.save(any(Nutricionista.class))).thenAnswer(i -> i.getArgument(0));

        Nutricionista guardado = service.guardar(crearNutricionista("09:00 a 13:00"));

        assertEquals("NUT005", guardado.getCodigo());
        verify(repository, times(1)).save(any(Nutricionista.class));
    }

    @Test
    void guardar_conHorarioInvertido_debeLanzarError() {
        Exception e = assertThrows(IllegalArgumentException.class,
                () -> service.guardar(crearNutricionista("17:00 a 09:00")));

        assertEquals("La hora de inicio debe ser anterior a la hora de término", e.getMessage());
        verify(repository, never()).save(any(Nutricionista.class));
    }

    @Test
    void guardar_conCorreoRepetido_debeLanzarError() {
        Nutricionista existente = crearNutricionista("09:00 a 13:00");
        existente.setId(1);
        when(repository.findByCodigo("NUT005")).thenReturn(Optional.empty());
        when(repository.findByCorreo("sofia.paz@nutrivida.cl")).thenReturn(Optional.of(existente));

        Exception e = assertThrows(IllegalArgumentException.class,
                () -> service.guardar(crearNutricionista("09:00 a 13:00")));

        assertEquals("Ya existe un nutricionista con ese correo", e.getMessage());
    }

    @Test
    void guardar_conDiasQueNoSonDiasDeLaSemana_debeLanzarError() {
        Nutricionista datos = crearNutricionista("09:00 a 13:00");
        datos.setDiasAtencion("todos");

        Exception e = assertThrows(IllegalArgumentException.class, () -> service.guardar(datos));

        assertTrue(e.getMessage().startsWith("Los días de atención deben nombrar días de la semana"));
        verify(repository, never()).save(any());
    }
}
