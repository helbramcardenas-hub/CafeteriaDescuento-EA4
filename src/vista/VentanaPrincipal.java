package vista;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import modelo.DescuentoPorMonto;
import modelo.ReglaDescuento;
import persistencia.ConexionBD;

public class VentanaPrincipal extends JFrame {

    private final JTextField campoMonto = new JTextField(10);
    private final JButton botonCalcular = new JButton("Calcular Descuento");
    private final JTextArea areaResultado = new JTextArea(10, 30);
    private final ReglaDescuento regla = new DescuentoPorMonto();

    public VentanaPrincipal() {
        setTitle("Descuentos de la Cafetería");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panelSuperior = new JPanel(new FlowLayout());
        panelSuperior.add(new JLabel("Monto total:"));
        panelSuperior.add(campoMonto);
        panelSuperior.add(botonCalcular);

        areaResultado.setEditable(false);

        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        panelPrincipal.add(new JScrollPane(areaResultado), BorderLayout.CENTER);

        add(panelPrincipal);
        pack();
        setLocationRelativeTo(null);

        botonCalcular.addActionListener(e -> calcularDescuento());

        areaResultado.append(ConexionBD.probarConexion() + "\n");
    }

    private void calcularDescuento() {
        try {
            String texto = campoMonto.getText().trim().replace(',', '.');
            double monto = Double.parseDouble(texto);

            if (monto < 0) {
                areaResultado.append("Error: el monto no puede ser negativo.\n");
                return;
            }

            double montoFinal = regla.aplicar(monto);
            areaResultado.append("Monto original: " + monto + "\n");
            areaResultado.append("Monto final: " + montoFinal + "\n");
        } catch (NumberFormatException ex) {
            areaResultado.append("Error: ingrese un número válido.\n");
        }
    }
}
