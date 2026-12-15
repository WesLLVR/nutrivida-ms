package cl.duoc.citaMS.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cl.duoc.citaMS.client.CatalogoClient;
import cl.duoc.citaMS.client.UsuarioClient;
import cl.duoc.citaMS.dto.CitaDetalleDTO;
import cl.duoc.citaMS.dto.NutricionistaDTO;
import cl.duoc.citaMS.dto.SolicitudCitaDTO;
import cl.duoc.citaMS.dto.UsuarioDTO;
import cl.duoc.citaMS.model.Cita;
import cl.duoc.citaMS.repository.CitaRepository;

@Service
public class CitaService {

    public static final String PENDIENTE = "PENDIENTE";
    public static final String CONFIRMADA = "CONFIRMADA";
    public static final String CANCELADA = "CANCELADA";

    @Autowired
    private CitaRepository citaRepository;

    @Autowired
    private CatalogoClient catalogoClient;

    @Autowired
    private UsuarioClient usuarioClient;

    public Cita solicitar(Integer pacienteId, SolicitudCitaDTO datos) {
        if (datos.getNutricionistaId() == null || datos.getMotivo() == null || datos.getMotivo().isBlank()) {
            throw new IllegalArgumentException("Debe elegir un nutricionista e indicar el motivo");
        }
        if (datos.getMotivo().length() > 300) {
            throw new IllegalArgumentException("El motivo no puede tener más de 300 caracteres");
        }
        validarFechaYHora(datos.getFecha(), datos.getHora());
        NutricionistaDTO nutricionista = buscarNutricionista(datos.getNutricionistaId());
        validarHorario(nutricionista, datos.getFecha(), datos.getHora());
        validarPaciente(pacienteId, datos.getFecha(), datos.getHora());

        Cita cita = new Cita(null, pacienteId, datos.getNutricionistaId(), datos.getFecha(),
                datos.getHora(), datos.getMotivo(), PENDIENTE);
        return citaRepository.save(cita);
    }

    public List<CitaDetalleDTO> listarTodas() {
        return aDetalle(citaRepository.findAll());
    }

    public List<CitaDetalleDTO> misCitas(String rol, Integer usuarioId, String correo) {
        if (rol.equals("NUTRICIONISTA")) {
            Integer nutricionistaId = idNutricionista(correo);
            return aDetalle(citaRepository.findByNutricionistaIdOrderByFechaAscHoraAsc(nutricionistaId));
        }
        return aDetalle(citaRepository.findByPacienteIdOrderByFechaAscHoraAsc(usuarioId));
    }

    public CitaDetalleDTO buscar(Integer id, String rol, Integer usuarioId, String correo) {
        Cita cita = buscarPorId(id);
        if (!puedeVer(cita, rol, usuarioId, correo)) {
            throw new SecurityException("No puedes ver citas de otros usuarios");
        }
        return aDetalle(List.of(cita)).get(0);
    }

    public List<String> horasOcupadas(Integer nutricionistaId, LocalDate fecha) {
        List<String> horas = new ArrayList<>();
        for (Cita cita : citaRepository.findByNutricionistaIdAndFechaAndEstadoNot(nutricionistaId, fecha, CANCELADA)) {
            horas.add(cita.getHora());
        }
        return horas;
    }

    public Cita confirmar(Integer id, String rol, String correo) {
        Cita cita = buscarPorId(id);

        if (rol.equals("NUTRICIONISTA") && !cita.getNutricionistaId().equals(idNutricionista(correo))) {
            throw new SecurityException("Solo puedes confirmar citas de tu agenda");
        }
        if (!rol.equals("NUTRICIONISTA") && !rol.equals("ADMINISTRADOR")) {
            throw new SecurityException("Solo el nutricionista o el administrador confirman citas");
        }
        if (!cita.getEstado().equals(PENDIENTE)) {
            throw new IllegalArgumentException("Solo se pueden confirmar citas pendientes");
        }

        cita.setEstado(CONFIRMADA);
        return citaRepository.save(cita);
    }

    public Cita cancelar(Integer id, String rol, Integer usuarioId, String correo) {
        Cita cita = buscarPorId(id);

        if (!puedeVer(cita, rol, usuarioId, correo)) {
            throw new SecurityException("No puedes cancelar citas de otros usuarios");
        }
        if (cita.getEstado().equals(CANCELADA)) {
            throw new IllegalArgumentException("La cita ya está cancelada");
        }
        if (cita.getFecha().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("No se puede cancelar una cita que ya pasó");
        }

        cita.setEstado(CANCELADA);
        return citaRepository.save(cita);
    }

    public Cita reprogramar(Integer id, LocalDate fecha, String hora, String rol, Integer usuarioId) {
        Cita cita = buscarPorId(id);

        boolean esDueno = rol.equals("PACIENTE") && cita.getPacienteId().equals(usuarioId);
        if (!esDueno && !rol.equals("ADMINISTRADOR")) {
            throw new SecurityException("Solo puedes reprogramar tus propias citas");
        }
        if (cita.getEstado().equals(CANCELADA)) {
            throw new IllegalArgumentException("No se puede reprogramar una cita cancelada");
        }
        if (cita.getFecha().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("No se puede reprogramar una cita que ya pasó");
        }
        if (cita.getFecha().equals(fecha) && cita.getHora().equals(hora)) {
            throw new IllegalArgumentException("La cita ya está en esa fecha y hora");
        }
        validarFechaYHora(fecha, hora);
        NutricionistaDTO nutricionista = buscarNutricionista(cita.getNutricionistaId());
        validarHorario(nutricionista, fecha, hora);
        validarPaciente(cita.getPacienteId(), fecha, hora);

        cita.setFecha(fecha);
        cita.setHora(hora);
        cita.setEstado(PENDIENTE);
        return citaRepository.save(cita);
    }

    public void eliminar(Integer id) {
        if (!citaRepository.existsById(id)) {
            throw new RuntimeException("Cita no encontrada");
        }
        citaRepository.deleteById(id);
    }

    private Cita buscarPorId(Integer id) {
        return citaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cita no encontrada"));
    }

    private void validarFechaYHora(LocalDate fecha, String hora) {
        if (fecha == null || hora == null) {
            throw new IllegalArgumentException("Debe indicar fecha y hora");
        }
        if (fecha.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha no puede ser anterior a hoy");
        }
        if (fecha.isAfter(LocalDate.now().plusDays(90))) {
            throw new IllegalArgumentException("Solo se pueden pedir citas hasta 90 días hacia adelante");
        }
        if (!hora.matches("^([01][0-9]|2[0-3]):00$")) {
            throw new IllegalArgumentException("La hora debe ser una hora exacta, por ejemplo 10:00");
        }
        if (fecha.equals(LocalDate.now()) && !LocalTime.parse(hora).isAfter(LocalTime.now())) {
            throw new IllegalArgumentException("Esa hora ya pasó, elija una hora más tarde");
        }
    }

    private NutricionistaDTO buscarNutricionista(Integer id) {
        try {
            return catalogoClient.obtenerNutricionista(id);
        } catch (Exception e) {
            throw new IllegalArgumentException("El nutricionista no existe");
        }
    }

    private void validarHorario(NutricionistaDTO nutricionista, LocalDate fecha, String hora) {
        if (!atiendeEseDia(nutricionista.getDiasAtencion(), fecha)) {
            throw new IllegalArgumentException(nutricionista.getNombre() + " no atiende ese día. Atiende: "
                    + nutricionista.getDiasAtencion());
        }
        if (!dentroDelHorario(nutricionista.getHorario(), hora)) {
            throw new IllegalArgumentException("La hora está fuera del horario de atención (" + nutricionista.getHorario() + ")");
        }
        if (citaRepository.existsByNutricionistaIdAndFechaAndHoraAndEstadoNot(nutricionista.getId(), fecha, hora, CANCELADA)) {
            throw new IllegalArgumentException("El nutricionista ya tiene una cita en ese horario");
        }
    }

    private void validarPaciente(Integer pacienteId, LocalDate fecha, String hora) {
        if (citaRepository.existsByPacienteIdAndFechaAndHoraAndEstadoNot(pacienteId, fecha, hora, CANCELADA)) {
            throw new IllegalArgumentException("Ya tienes otra cita a esa misma fecha y hora");
        }
    }

    public boolean atiendeEseDia(String diasAtencion, LocalDate fecha) {
        String[] dias = { "lunes", "martes", "miercoles", "jueves", "viernes", "sabado", "domingo" };
        String texto = sinTildes(diasAtencion);
        int dia = fecha.getDayOfWeek().getValue() - 1;

        for (int inicio = 0; inicio < dias.length; inicio++) {
            for (int fin = 0; fin < dias.length; fin++) {
                if (texto.contains(dias[inicio] + " a " + dias[fin])) {
                    return dia >= inicio && dia <= fin;
                }
            }
        }
        for (String nombre : dias) {
            if (texto.contains(nombre)) {
                return texto.contains(dias[dia]);
            }
        }
        return true;
    }

    public boolean dentroDelHorario(String horario, String hora) {
        if (horario == null || !horario.matches("^\\d{2}:00 a \\d{2}:00$")) {
            return true;
        }
        int inicio = Integer.parseInt(horario.substring(0, 2));
        int fin = Integer.parseInt(horario.substring(8, 10));
        int pedida = Integer.parseInt(hora.substring(0, 2));
        return pedida >= inicio && pedida < fin;
    }

    private String sinTildes(String texto) {
        if (texto == null) {
            return "";
        }
        return texto.toLowerCase().replace("á", "a").replace("é", "e").replace("í", "i")
                .replace("ó", "o").replace("ú", "u");
    }

    private boolean puedeVer(Cita cita, String rol, Integer usuarioId, String correo) {
        if (rol.equals("ADMINISTRADOR")) {
            return true;
        }
        if (rol.equals("PACIENTE")) {
            return cita.getPacienteId().equals(usuarioId);
        }
        if (rol.equals("NUTRICIONISTA")) {
            return cita.getNutricionistaId().equals(idNutricionista(correo));
        }
        return false;
    }

    private Integer idNutricionista(String correo) {
        try {
            return catalogoClient.obtenerNutricionistaPorCorreo(correo).getId();
        } catch (Exception e) {
            throw new SecurityException("Tu usuario no está asociado a un nutricionista");
        }
    }

    private List<CitaDetalleDTO> aDetalle(List<Cita> citas) {
        List<CitaDetalleDTO> lista = new ArrayList<>();
        for (Cita cita : citas) {
            lista.add(new CitaDetalleDTO(cita.getId(), cita.getFecha(), cita.getHora(), cita.getMotivo(),
                    cita.getEstado(), cita.getPacienteId(), nombrePaciente(cita.getPacienteId()),
                    cita.getNutricionistaId(), nombreNutricionista(cita.getNutricionistaId())));
        }
        return lista;
    }

    private String nombrePaciente(Integer id) {
        try {
            UsuarioDTO usuario = usuarioClient.obtenerUsuario(id);
            return usuario.getNombre() + " " + usuario.getApellidos();
        } catch (Exception e) {
            return "Paciente " + id;
        }
    }

    private String nombreNutricionista(Integer id) {
        try {
            NutricionistaDTO nutricionista = catalogoClient.obtenerNutricionista(id);
            return nutricionista.getNombre();
        } catch (Exception e) {
            return "Nutricionista " + id;
        }
    }
}
