package interfaz;

import datos.GestorCuentas;
import modelo.CuentaBancaria;

import javax.swing.*;
import java.awt.*;

public class VentanaAlta extends JDialog {

    private final GestorCuentas gestorCuentas;

    private JTextField campoNumCuenta;
    private JTextField campoSaldo;
    private JTextField campoTipoCuenta;

    public VentanaAlta(
            JFrame ventanaPrincipal,
            GestorCuentas gestorCuentas) {

        super(ventanaPrincipal, "Alta de cuenta bancaria", true);

        this.gestorCuentas = gestorCuentas;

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
                new JLabel("Número de cuenta:");

        JLabel etiquetaSaldo =
                new JLabel("Saldo:");

        JLabel etiquetaTipoCuenta =
                new JLabel("Tipo de cuenta:");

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

        JButton botonAceptar = new JButton("Aceptar");
        JButton botonCancelar = new JButton("Cancelar");

        botonAceptar.addActionListener(e -> darAltaCuenta());

        botonCancelar.addActionListener(e -> dispose());

        panelBotones.add(botonAceptar);
        panelBotones.add(botonCancelar);

        setLayout(new BorderLayout());

        add(panelFormulario, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }

    private void darAltaCuenta() {

        String numCuenta =
                campoNumCuenta.getText().trim();

        String saldoTexto =
                campoSaldo.getText().trim();

        String tipoCuenta =
                campoTipoCuenta.getText().trim();

        if (numCuenta.isEmpty()
                || saldoTexto.isEmpty()
                || tipoCuenta.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Todos los campos son obligatorios.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        double saldo;

        try {

            saldo = Double.parseDouble(saldoTexto);

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "El saldo debe ser un número válido.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        CuentaBancaria cuenta = new CuentaBancaria(
                numCuenta,
                saldo,
                tipoCuenta
        );

        if (gestorCuentas.altaCuenta(cuenta)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Cuenta bancaria creada correctamente.",
                    "Alta realizada",
                    JOptionPane.INFORMATION_MESSAGE
            );

            dispose();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Ya existe una cuenta con ese número.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
