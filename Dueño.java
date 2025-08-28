import java.util.ArrayList;
import java.util.List;

public class Dueño {
    private String nombre;
    private String telefono;
    private String direccion;
    private List<Mascota> mascotas;

    public Dueño(String nombre, String telefono, String direccion) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.direccion = direccion;
        this.mascotas = new ArrayList<>();
    }

    public void agregarMascota(Mascota mascota) {
        mascotas.add(mascota);
    }

    public String getNombre() { return nombre; }
    public String getTelefono() { return telefono; }
    public String getDireccion() { return direccion; }
    public List<Mascota> getMascotas() { return mascotas; }
}
