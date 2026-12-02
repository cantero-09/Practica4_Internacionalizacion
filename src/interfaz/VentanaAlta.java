package interfaz;

import datos.GestorCuentas;
import internacionalizacion.GestorIdiomas;
import modelo.CuentaBancaria;

import javax.swing.*;
import java.awt.*;

public class VentanaAlta extends JDialog {

    private final GestorCuentas gestorCuentas;
    private final GestorIdiomas gestorIdiomas;

    private JTextField campoNumCuenta;
    private JTextField campoSaldo;
    private JTextField campoTipoCuenta;

    public VentanaAlta(
            JFrame ventanaPrincipal,
            GestorCuentas gestorCuentas,
            GestorIdiomas gestorIdiomas) {

        super(ventanaPrincipal, "", true);

        this.gestorCuentas = gestorCuentas;
        this.gestorIdiomas = gestorIdiomas;

        setTitle(gestorIdiomas.getTexto(11));

        setSize(420, 230);
        setResizable(false);
        setLocationRelativeTo(ventanaPrincipal);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        crearFormulario();
    }

    private void crearFormulario() {

        JPanel panelFormulario = new JPanel(
                new GridLayout(3, 2, 8, 10)
        );

        panelFormulario.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 10, 15)
        );

        JLabel etiquetaNumCuenta =
                new JLabel(gestorIdiomas.getTexto(12));

        JLabel etiquetaSaldo =
                new JLabel(gestorIdiomas.getTexto(13));

        JLabel etiquetaTipoCuenta =
                new JLabel(gestorIdiomas.getTexto(14));

        campoNumCuenta = new JTextField();
        campoSaldo = new JTextField();
        campoTipoCuenta = new JTextField();

        panelFormulario.add(etiquetaNumCuenta);
        panelFormulario.add(campoNumCuenta);

        panelFormulario.add(etiquetaSaldo);
        panelFormulario.add(campoSaldo);

        panelFormulario.add(etiquetaTipoCuenta);
        panelFormulario.add(campoTipoCuenta);

        JPanel panelBotones = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        JButton botonAceptar = new JButton(
                gestorIdiomas.getTexto(15)
        );

        JButton botonCancelar = new JButton(
                gestorIdiomas.getTexto(16)
        );

        botonAceptar.addActionListener(e -> darAltaCuenta());

        botonCancelar.addActionListener(e -> dispose());

        panelBotones.add(botonAceptar);
        panelBotones.add(botonCancelar);

        setLayout(new BorderLayout());

        add(panelFormulario, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }

    // Realizar el alta de la cuenta
    private void darAltaCuenta() {

        String numCuenta =
                campoNumCuenta.getText().trim();

        String saldoTexto =
                campoSaldo.getText().trim();

        String tipoCuenta =
                campoTipoCuenta.getText().trim();

        // Comprobar campos vacíos
        if (numCuenta.isEmpty()
                || saldoTexto.isEmpty()
                || tipoCuenta.isEmpty()) {

            mostrarMensaje(
                    gestorIdiomas.getTexto(17),
                    gestorIdiomas.getTexto(22),
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        // Convertir el saldo
        double saldo;

        try {

            saldo = Double.parseDouble(saldoTexto);

        } catch (NumberFormatException e) {

            mostrarMensaje(
                    gestorIdiomas.getTexto(18),
                    gestorIdiomas.getTexto(22),
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        // Crear la cuenta bancaria
        CuentaBancaria cuenta = new CuentaBancaria(
                numCuenta,
                saldo,
                tipoCuenta
        );

        // Intentar dar de alta
        if (gestorCuentas.altaCuenta(cuenta)) {

            mostrarMensaje(
                    gestorIdiomas.getTexto(19),
                    gestorIdiomas.getTexto(20),
                    JOptionPane.INFORMATION_MESSAGE
            );

            dispose();

        } else {

            mostrarMensaje(
                    gestorIdiomas.getTexto(21),
                    gestorIdiomas.getTexto(22),
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Mostrar mensajes con el botón internacionalizado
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
