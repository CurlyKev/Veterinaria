import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        ControladorVeterinaria controlador = new ControladorVeterinaria();
        SwingUtilities.invokeLater(() -> {
            VistaVeterinariaGUI gui = new VistaVeterinariaGUI(controlador);
            gui.setVisible(true);
        });
    }
}

