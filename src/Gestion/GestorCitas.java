package Gestion;

import MisClases.Cita;
import MisClases.EstadoCita;
import java.util.ArrayList;
import java.util.List;

public class GestorCitas {

    private static GestorCitas instancia;
    private final List<Cita> citas = new ArrayList<>();
    private int contador = 1;

    private GestorCitas() {}

    public static GestorCitas getInstance() {
        if (instancia == null) instancia = new GestorCitas();
        return instancia;
    }

    public String registrarCita(Cita c) {
        citas.add(c);
        return c.getCodigo();
    }

    public String generarCodigo() {
        return String.format("CIT%03d", contador++);
    }

    public Cita buscarCita(String codigo) {
        return citas.stream()
                .filter(c -> c.getCodigo().equalsIgnoreCase(codigo))
                .findFirst()
                .orElse(null);
    }

    public int contarPorEstado(EstadoCita estado) {
        return (int) citas.stream().filter(c -> c.getEstado() == estado).count();
    }

    public int contarPorPrioridad(String prioridad) {
        return (int) citas.stream()
                .filter(c -> c.getTriaje() != null && c.getTriaje().getPrioridad().equalsIgnoreCase(prioridad))
                .count();
    }

    public double totalRecaudado() {
        return citas.stream()
                .filter(c -> c.getEstado() == EstadoCita.ATENDIDA)
                .map(c -> c.getPaciente().calcularTarifa(30.0))
                .reduce(0.0, Double::sum);
    }

    public List<Cita> getCitas() { return citas; }
    public int cantidadCitas() { return citas.size(); }
}
