package interfaz;

import datos.GestorCuentas;
import internacionalizacion.GestorIdiomas;

import javax.swing.*;
import java.awt.*;

public class VentanaBaja extends JDialog {

    private final GestorCuentas gestorCuentas;
    private final GestorIdiomas gestorIdiomas;

    private JTextField campoNumCuenta;

    public VentanaBaja(
            JFrame ventanaPrincipal,
            GestorCuentas gestorCuentas,
            GestorIdiomas gestorIdiomas) {

        super(ventanaPrincipal, "", true);

        this.gestorCuentas = gestorCuentas;
        this.gestorIdiomas = gestorIdiomas;

        setTitle(gestorIdiomas.getTexto(23));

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
                new JLabel(gestorIdiomas.getTexto(12));

        campoNumCuenta = new JTextField();

        panelFormulario.add(etiquetaNumCuenta);
        panelFormulario.add(campoNumCuenta);

        JPanel panelBotones = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        JButton botonEliminar = new JButton(
                gestorIdiomas.getTexto(24)
        );

        JButton botonCancelar = new JButton(
                gestorIdiomas.getTexto(16)
        );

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

            mostrarMensaje(
                    gestorIdiomas.getTexto(25),
                    gestorIdiomas.getTexto(22),
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        if (gestorCuentas.consultarCuenta(numCuenta) == null) {

            mostrarMensaje(
                    gestorIdiomas.getTexto(26),
                    gestorIdiomas.getTexto(22),
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        String mensajeConfirmacion =
                gestorIdiomas.getTexto(27).replace("{0}", numCuenta);

        Object[] botones = {
                gestorIdiomas.getTexto(29),
                gestorIdiomas.getTexto(30)
        };

        int respuesta = JOptionPane.showOptionDialog(
                this,
                mensajeConfirmacion,
                gestorIdiomas.getTexto(28),
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                botones,
                botones[0]
        );

        if (respuesta != 0) {
            return;
        }

        if (gestorCuentas.bajaCuenta(numCuenta)) {

            mostrarMensaje(
                    gestorIdiomas.getTexto(31),
                    gestorIdiomas.getTexto(32),
                    JOptionPane.INFORMATION_MESSAGE
            );

            dispose();

        } else {

            mostrarMensaje(
                    gestorIdiomas.getTexto(33),
                    gestorIdiomas.getTexto(22),
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void mostrarMensaje(
            String mensaje,
            String titulo,
            int tipo) {

        Object[] botones = {
                gestorIdiomas.getTexto(15)
        };

        JOptionPane.showOptionDialog(
                this,
                mensaje,
                titulo,
                JOptionPane.DEFAULT_OPTION,
                tipo,
                null,
                botones,
                botones[0]
        );
    }
}