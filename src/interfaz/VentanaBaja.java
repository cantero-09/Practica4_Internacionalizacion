package interfaz;

import datos.GestorCuentas;

import javax.swing.*;
import java.awt.*;

public class VentanaBaja extends JDialog {

    private final GestorCuentas gestorCuentas;

    private JTextField campoNumCuenta;

    public VentanaBaja(
            JFrame ventanaPrincipal,
            GestorCuentas gestorCuentas) {

        super(ventanaPrincipal, "Baja de cuenta bancaria", true);

        this.gestorCuentas = gestorCuentas;

        setSize(400, 150);
        setResizable(false);
        setLocationRelativeTo(ventanaPrincipal);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        crearFormulario();
    }

    private void crearFormulario() {

        JPanel panelFormulario = new JPanel(
                new GridLayout(1, 2, 8, 10)
        );

        panelFormulario.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 10, 15)
        );

        JLabel etiquetaNumCuenta =
                new JLabel("Número de cuenta:");

        campoNumCuenta = new JTextField();

        panelFormulario.add(etiquetaNumCuenta);
        panelFormulario.add(campoNumCuenta);

        JPanel panelBotones = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        JButton botonEliminar = new JButton("Eliminar");
        JButton botonCancelar = new JButton("Cancelar");

        botonEliminar.addActionListener(e -> eliminarCuenta());

        botonCancelar.addActionListener(e -> dispose());

        panelBotones.add(botonEliminar);
        panelBotones.add(botonCancelar);

        setLayout(new BorderLayout());

        add(panelFormulario, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }

    private void eliminarCuenta() {

        String numCuenta = campoNumCuenta.getText().trim();

        if (numCuenta.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Debes introducir un número de cuenta.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        if (gestorCuentas.consultarCuenta(numCuenta) == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "No existe ninguna cuenta con ese número.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(
                this,
                "¿Deseas eliminar la cuenta " + numCuenta + "?",
                "Confirmar baja",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }

        if (gestorCuentas.bajaCuenta(numCuenta)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Cuenta bancaria eliminada correctamente.",
                    "Baja realizada",
                    JOptionPane.INFORMATION_MESSAGE
            );

            dispose();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "No se ha podido eliminar la cuenta.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
