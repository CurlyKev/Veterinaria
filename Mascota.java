import java.util.ArrayList;
import java.util.List;

public class Mascota {
    private String nombre;
    private String especie;
    private String raza;
    private int edad;
    private Dueño dueño;
    private List<Consulta> consultas;

    public Mascota(String nombre, String especie, String raza, int edad, Dueño dueño) {
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.edad = edad;
        this.dueño = dueño;
        this.consultas = new ArrayList<>();
    }

    public void agregarConsulta(Consulta consulta) {
        consultas.add(consulta);
    }

    public String getNombre() { return nombre; }
    public String getEspecie() { return especie; }
    public String getRaza() { return raza; }
    public int getEdad() { return edad; }
    public Dueño getDueño() { return dueño; }
    public List<Consulta> getConsultas() { return consultas; }
}

