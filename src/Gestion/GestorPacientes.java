package Gestion;

import MisClases.Paciente;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class GestorPacientes {

    private static GestorPacientes instancia;
    private final List<Paciente> pacientes = new ArrayList<>();
    private int contador = 1;

    private GestorPacientes() {}

    public static GestorPacientes getInstance() {
        if (instancia == null) instancia = new GestorPacientes();
        return instancia;
    }

    public String registrarPaciente(Paciente p) {
        if (buscarPorDni(p.getDni()) != null) return null;
        String codigo = String.format("PAC%03d", contador++);
        p.setCodigo(codigo);
        pacientes.add(p);
        return codigo;
    }

    public Paciente buscarPorDni(String dni) {
        return pacientes.stream()
                .filter(p -> p.getDni().equals(dni))
                .findFirst()
                .orElse(null);
    }

    public List<Paciente> buscarPorTexto(String texto) {
        return pacientes.stream()
                .filter(p -> p.getDni().contains(texto) || p.getNombre().toLowerCase().contains(texto.toLowerCase()))
                .collect(Collectors.toList());
    }

    public double promedioEdad() {
        if (pacientes.isEmpty()) return 0;
        int suma = pacientes.stream().map(Paciente::getEdad).reduce(0, Integer::sum);
        return Math.round(((double) suma / pacientes.size()) * 10.0) / 10.0;
    }

    public List<Paciente> getPacientes() { return pacientes; }
    public int cantidadPacientes() { return pacientes.size(); }
}
