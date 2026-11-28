
package cafeteriadescuentos;

import javax.swing.SwingUtilities;
import vista.VentanaPrincipal;

public class CafeteriaDescuentos {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }
}