package interfaz;

import datos.GestorCuentas;
import modelo.CuentaBancaria;

import javax.swing.*;
import java.awt.*;

public class VentanaModificacion extends JDialog {

    private final GestorCuentas gestorCuentas;

    private JTextField campoBusqueda;
    private JTextField campoNumCuenta;
    private JTextField campoSaldo;
    private JTextField campoTipoCuenta;

    private JButton botonBuscar;
    private JButton botonGuardar;

    private String numCuentaActual;

    public VentanaModificacion(
            JFrame ventanaPrincipal,
            GestorCuentas gestorCuentas) {

        super(
                ventanaPrincipal,
                "Modificación de cuenta bancaria",
                true
        );

        this.gestorCuentas = gestorCuentas;

        setSize(480, 290);
        setResizable(false);
        setLocationRelativeTo(ventanaPrincipal);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        crearFormulario();
    }

    private void crearFormulario() {

        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));

        panelPrincipal.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 10, 15)
        );

        JPanel panelBusqueda = new JPanel(new BorderLayout(8, 0));

        JLabel etiquetaBusqueda =
                new JLabel("Número de cuenta actual:");

        campoBusqueda = new JTextField();

        botonBuscar = new JButton("Buscar");

        botonBuscar.addActionListener(e -> buscarCuenta());

        panelBusqueda.add(etiquetaBusqueda, BorderLayout.NORTH);
        panelBusqueda.add(campoBusqueda, BorderLayout.CENTER);
        panelBusqueda.add(botonBuscar, BorderLayout.EAST);

        JPanel panelDatos = new JPanel(
                new GridLayout(3, 2, 8, 10)
        );

        panelDatos.setBorder(
                BorderFactory.createTitledBorder("Datos de la cuenta")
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

        panelDatos.add(etiquetaNumCuenta);
        panelDatos.add(campoNumCuenta);

        panelDatos.add(etiquetaSaldo);
        panelDatos.add(campoSaldo);

        panelDatos.add(etiquetaTipoCuenta);
        panelDatos.add(campoTipoCuenta);

        habilitarEdicion(false);

        JPanel panelBotones = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        botonGuardar = new JButton("Guardar cambios");
        JButton botonCancelar = new JButton("Cancelar");

        botonGuardar.setEnabled(false);

        botonGuardar.addActionListener(e -> modificarCuenta());

        botonCancelar.addActionListener(e -> dispose());

        panelBotones.add(botonGuardar);
        panelBotones.add(botonCancelar);

        JPanel panelCentral = new JPanel(new BorderLayout(10, 10));

        panelCentral.add(panelBusqueda, BorderLayout.NORTH);
        panelCentral.add(panelDatos, BorderLayout.CENTER);

        panelPrincipal.add(panelCentral, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        add(panelPrincipal);
    }

    private void buscarCuenta() {

        String numCuenta = campoBusqueda.getText().trim();

        if (numCuenta.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Debes introducir un número de cuenta.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        CuentaBancaria cuenta =
                gestorCuentas.consultarCuenta(numCuenta);

        if (cuenta == null) {

            numCuentaActual = null;

            campoNumCuenta.setText("");
            campoSaldo.setText("");
            campoTipoCuenta.setText("");

            habilitarEdicion(false);

            botonGuardar.setEnabled(false);

            JOptionPane.showMessageDialog(
                    this,
                    "No existe ninguna cuenta con ese número.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        numCuentaActual = cuenta.getNumCuenta();

        campoNumCuenta.setText(cuenta.getNumCuenta());
        campoSaldo.setText(Double.toString(cuenta.getSaldo()));
        campoTipoCuenta.setText(cuenta.getTipoCuenta());

        habilitarEdicion(true);

        campoBusqueda.setEditable(false);
        botonBuscar.setEnabled(false);

        botonGuardar.setEnabled(true);
    }

    private void habilitarEdicion(boolean habilitar) {

        if (campoNumCuenta != null) {
            campoNumCuenta.setEditable(habilitar);
        }

        if (campoSaldo != null) {
            campoSaldo.setEditable(habilitar);
        }

        if (campoTipoCuenta != null) {
            campoTipoCuenta.setEditable(habilitar);
        }
    }

    private void modificarCuenta() {

        String nuevoNumCuenta =
                campoNumCuenta.getText().trim();

        String nuevoSaldoTexto =
                campoSaldo.getText().trim();

        String nuevoTipoCuenta =
                campoTipoCuenta.getText().trim();

        if (nuevoNumCuenta.isEmpty()
                || nuevoSaldoTexto.isEmpty()
                || nuevoTipoCuenta.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Todos los campos son obligatorios.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        double nuevoSaldo;

        try {

            nuevoSaldo = Double.parseDouble(nuevoSaldoTexto);

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "El saldo debe ser un número válido.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        CuentaBancaria otraCuenta =
                gestorCuentas.consultarCuenta(nuevoNumCuenta);

        if (otraCuenta != null
                && !nuevoNumCuenta.equals(numCuentaActual)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ya existe una cuenta con ese número.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        boolean resultado = gestorCuentas.modificarCuenta(
                numCuentaActual,
                nuevoNumCuenta,
                nuevoSaldo,
                nuevoTipoCuenta
        );

        if (resultado) {

            JOptionPane.showMessageDialog(
                    this,
                    "Cuenta bancaria modificada correctamente.",
                    "Modificación realizada",
                    JOptionPane.INFORMATION_MESSAGE
            );

            dispose();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "No se ha podido modificar la cuenta.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
