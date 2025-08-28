import java.time.LocalDate;
import java.util.*;

public class ControladorVeterinaria {
    private List<Dueño> dueños = new ArrayList<>();
    private List<Mascota> mascotas = new ArrayList<>();
    private List<Consulta> consultas = new ArrayList<>();
    private Reporte reporte = new Reporte();

    public Dueño registrarDueño(String nombre, String telefono, String direccion) {
        Dueño dueño = new Dueño(nombre, telefono, direccion);
        dueños.add(dueño);
        return dueño;
    }

    public Mascota registrarMascota(String nombre, String especie, String raza, int edad, Dueño dueño) {
        Mascota mascota = new Mascota(nombre, especie, raza, edad, dueño);
        dueño.agregarMascota(mascota);
        mascotas.add(mascota);
        return mascota;
    }

    public void registrarConsulta(LocalDate fecha, String motivo, String tratamiento, Mascota mascota) {
        Consulta consulta = new Consulta(fecha, motivo, tratamiento, mascota);
        mascota.agregarConsulta(consulta);
        consultas.add(consulta);
    }

    public String especieMasAtendida() {
        return reporte.especieMasAtendida(mascotas);
    }

    public Mascota mascotaMasConsultada() {
        return reporte.mascotaMasConsultada(mascotas);
    }

    public double promedioConsultasMensuales() {
        return reporte.promedioConsultasMensuales(consultas);
    }

    public List<Dueño> getDueños() { return dueños; }
    public List<Mascota> getMascotas() { return mascotas; }
    public List<Consulta> getConsultas() { return consultas; }
}


