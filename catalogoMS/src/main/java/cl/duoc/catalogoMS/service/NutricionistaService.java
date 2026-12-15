package cl.duoc.catalogoMS.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cl.duoc.catalogoMS.model.Nutricionista;
import cl.duoc.catalogoMS.repository.NutricionistaRepository;

@Service
public class NutricionistaService {

    @Autowired
    private NutricionistaRepository repository;

    public List<Nutricionista> listar() {
        return repository.findAll();
    }

    public Nutricionista buscarPorId(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nutricionista no encontrado"));
    }

    public Nutricionista buscarPorCorreo(String correo) {
        return repository.findByCorreo(correo)
                .orElseThrow(() -> new RuntimeException("Nutricionista no encontrado"));
    }

    public Nutricionista guardar(Nutricionista nutricionista) {
        validar(nutricionista, null);
        nutricionista.setId(null);
        return repository.save(nutricionista);
    }

    public Nutricionista actualizar(Integer id, Nutricionista datos) {
        Nutricionista nutricionista = buscarPorId(id);
        validar(datos, id);
        nutricionista.setCodigo(datos.getCodigo());
        nutricionista.setNombre(datos.getNombre());
        nutricionista.setEspecialidad(datos.getEspecialidad());
        nutricionista.setDiasAtencion(datos.getDiasAtencion());
        nutricionista.setHorario(datos.getHorario());
        nutricionista.setCorreo(datos.getCorreo());
        return repository.save(nutricionista);
    }

    public void eliminar(Integer id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Nutricionista no encontrado");
        }
        repository.deleteById(id);
    }

    private void validar(Nutricionista datos, Integer id) {
        if (vacio(datos.getCodigo()) || vacio(datos.getNombre()) || vacio(datos.getEspecialidad())
                || vacio(datos.getDiasAtencion())) {
            throw new IllegalArgumentException("Faltan datos obligatorios");
        }
        if (!tieneDiasValidos(datos.getDiasAtencion())) {
            throw new IllegalArgumentException("Los días de atención deben nombrar días de la semana, por ejemplo: Lunes a viernes");
        }
        if (datos.getCorreo() == null || !datos.getCorreo().matches("^[^@\\s]+@[^@\\s]+\\.[a-zA-Z]{2,}$")) {
            throw new IllegalArgumentException("Ingrese un correo válido");
        }
        if (datos.getHorario() == null || !datos.getHorario().matches("^([01][0-9]|2[0-3]):00 a ([01][0-9]|2[0-3]):00$")) {
            throw new IllegalArgumentException("El horario debe tener el formato 09:00 a 17:00");
        }
        if (datos.getHorario().substring(0, 5).compareTo(datos.getHorario().substring(8)) >= 0) {
            throw new IllegalArgumentException("La hora de inicio debe ser anterior a la hora de término");
        }

        Optional<Nutricionista> mismoCodigo = repository.findByCodigo(datos.getCodigo());
        if (mismoCodigo.isPresent() && !mismoCodigo.get().getId().equals(id)) {
            throw new IllegalArgumentException("Ya existe un nutricionista con ese código");
        }
        Optional<Nutricionista> mismoCorreo = repository.findByCorreo(datos.getCorreo());
        if (mismoCorreo.isPresent() && !mismoCorreo.get().getId().equals(id)) {
            throw new IllegalArgumentException("Ya existe un nutricionista con ese correo");
        }
    }

    private boolean vacio(String texto) {
        return texto == null || texto.isBlank();
    }

    private boolean tieneDiasValidos(String dias) {
        String texto = dias.toLowerCase().replace("á", "a").replace("é", "e");
        String[] nombres = { "lunes", "martes", "miercoles", "jueves", "viernes", "sabado", "domingo" };
        for (String nombre : nombres) {
            if (texto.contains(nombre)) {
                return true;
            }
        }
        return false;
    }
}
