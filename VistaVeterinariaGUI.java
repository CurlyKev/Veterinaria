import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class VistaVeterinariaGUI extends JFrame {
    private ControladorVeterinaria controlador;

    public VistaVeterinariaGUI(ControladorVeterinaria controlador) {
        this.controlador = controlador;
        setTitle("Clínica Veterinaria");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 1, 10, 10));

        JButton btnDueño = new JButton("Registrar Dueño");
        JButton btnMascota = new JButton("Registrar Mascota");
        JButton btnConsulta = new JButton("Registrar Consulta");
        JButton btnReportes = new JButton("Ver Reportes");
        JButton btnSalir = new JButton("Salir");

        btnDueño.addActionListener(e -> registrarDueño());
        btnMascota.addActionListener(e -> registrarMascota());
        btnConsulta.addActionListener(e -> registrarConsulta());
        btnReportes.addActionListener(e -> mostrarReportes());
        btnSalir.addActionListener(e -> System.exit(0));

        panel.add(btnDueño);
        panel.add(btnMascota);
        panel.add(btnConsulta);
        panel.add(btnReportes);
        panel.add(btnSalir);

        add(panel);
    }

    private void registrarDueño() {
        JTextField nombre = new JTextField();
        JTextField telefono = new JTextField();
        JTextField direccion = new JTextField();

        Object[] campos = {
            "Nombre:", nombre,
            "Teléfono:", telefono,
            "Dirección:", direccion
        };

        int opcion = JOptionPane.showConfirmDialog(this, campos, "Registrar Dueño", JOptionPane.OK_CANCEL_OPTION);
        if (opcion == JOptionPane.OK_OPTION) {
            controlador.registrarDueño(nombre.getText(), telefono.getText(), direccion.getText());
        }
    }

    private void registrarMascota() {
        JTextField nombreMascota = new JTextField();
        JTextField especie = new JTextField();
        JTextField raza = new JTextField();
        JTextField edad = new JTextField();
        JTextField nombreDueño = new JTextField();

        Object[] campos = {
            "Nombre Mascota:", nombreMascota,
            "Especie:", especie,
            "Raza:", raza,
            "Edad:", edad,
            "Nombre del Dueño:", nombreDueño
        };

        int opcion = JOptionPane.showConfirmDialog(this, campos, "Registrar Mascota", JOptionPane.OK_CANCEL_OPTION);
        if (opcion == JOptionPane.OK_OPTION) {
            Dueño dueño = controlador.getDueños().stream()
                .filter(d -> d.getNombre().equalsIgnoreCase(nombreDueño.getText()))
                .findFirst().orElse(null);
            if (dueño != null) {
                controlador.registrarMascota(nombreMascota.getText(), especie.getText(), raza.getText(),
                        Integer.parseInt(edad.getText()), dueño);
            } else {
                JOptionPane.showMessageDialog(this, "Dueño no encontrado.");
            }
        }
    }

    private void registrarConsulta() {
        JTextField nombreMascota = new JTextField();
        JTextField motivo = new JTextField();
        JTextField tratamiento = new JTextField();

        Object[] campos = {
            "Nombre Mascota:", nombreMascota,
            "Motivo:", motivo,
            "Tratamiento:", tratamiento
        };

        int opcion = JOptionPane.showConfirmDialog(this, campos, "Registrar Consulta", JOptionPane.OK_CANCEL_OPTION);
        if (opcion == JOptionPane.OK_OPTION) {
            Mascota mascota = controlador.getMascotas().stream()
                .filter(m -> m.getNombre().equalsIgnoreCase(nombreMascota.getText()))
                .findFirst().orElse(null);
            if (mascota != null) {
                controlador.registrarConsulta(LocalDate.now(), motivo.getText(), tratamiento.getText(), mascota);
            } else {
                JOptionPane.showMessageDialog(this, "Mascota no encontrada.");
            }
        }
    }

    private void mostrarReportes() {
        String especie = controlador.especieMasAtendida();
        Mascota mascota = controlador.mascotaMasConsultada();
        double promedio = controlador.promedioConsultasMensuales();

        String mensaje = "📊 Reportes:\n"
                + "Especie más atendida: " + especie + "\n"
                + "Mascota más consultada: " + (mascota != null ? mascota.getNombre() : "Ninguna") + "\n"
                + "Promedio mensual de consultas: " + String.format("%.2f", promedio);

        JOptionPane.showMessageDialog(this, mensaje, "Reportes", JOptionPane.INFORMATION_MESSAGE);
    }
}

