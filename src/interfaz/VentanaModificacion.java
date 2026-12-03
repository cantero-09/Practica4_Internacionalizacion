package interfaz;

import datos.GestorCuentas;
import internacionalizacion.GestorIdiomas;
import modelo.CuentaBancaria;

import javax.swing.*;
import java.awt.*;

public class VentanaModificacion extends JDialog {

    private final GestorCuentas gestorCuentas;
    private final GestorIdiomas gestorIdiomas;

    private JTextField campoBusqueda;
    private JTextField campoNumCuenta;
    private JTextField campoSaldo;
    private JTextField campoTipoCuenta;

    private JButton botonBuscar;
    private JButton botonGuardar;

    private String numCuentaActual;

    public VentanaModificacion(
            JFrame ventanaPrincipal,
            GestorCuentas gestorCuentas,
            GestorIdiomas gestorIdiomas) {

        super(ventanaPrincipal, "", true);

        this.gestorCuentas = gestorCuentas;
        this.gestorIdiomas = gestorIdiomas;

        setTitle(gestorIdiomas.getTexto(37));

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
                new JLabel(gestorIdiomas.getTexto(38));

        campoBusqueda = new JTextField();

        botonBuscar = new JButton(
                gestorIdiomas.getTexto(39)
        );

        botonBuscar.addActionListener(e -> buscarCuenta());

        panelBusqueda.add(etiquetaBusqueda, BorderLayout.NORTH);
        panelBusqueda.add(campoBusqueda, BorderLayout.CENTER);
        panelBusqueda.add(botonBuscar, BorderLayout.EAST);

        JPanel panelDatos = new JPanel(
                new GridLayout(3, 2, 8, 10)
        );

        panelDatos.setBorder(
                BorderFactory.createTitledBorder(
                        gestorIdiomas.getTexto(40)
                )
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

        botonGuardar = new JButton(
                gestorIdiomas.getTexto(41)
        );

        JButton botonCancelar = new JButton(
                gestorIdiomas.getTexto(16)
        );

        botonGuardar.setEnabled(false);

        botonGuardar.addActionListener(e -> modificarCuenta());

        botonCancelar.addActionListener(e -> dispose());

        panelBotones.add(botonGuardar);
        panelBotones.add(botonCancelar);

        JPanel panelCentral = new JPanel(
                new BorderLayout(10, 10)
        );

        panelCentral.add(panelBusqueda, BorderLayout.NORTH);
        panelCentral.add(panelDatos, BorderLayout.CENTER);

        panelPrincipal.add(panelCentral, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        add(panelPrincipal);
    }

    private void buscarCuenta() {

        String numCuenta = campoBusqueda.getText().trim();

        if (numCuenta.isEmpty()) {

            mostrarMensaje(
                    gestorIdiomas.getTexto(25),
                    gestorIdiomas.getTexto(22),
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

            mostrarMensaje(
                    gestorIdiomas.getTexto(26),
                    gestorIdiomas.getTexto(22),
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

            mostrarMensaje(
                    gestorIdiomas.getTexto(17),
                    gestorIdiomas.getTexto(22),
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        double nuevoSaldo;

        try {

            nuevoSaldo = Double.parseDouble(nuevoSaldoTexto);

        } catch (NumberFormatException e) {

            mostrarMensaje(
                    gestorIdiomas.getTexto(18),
                    gestorIdiomas.getTexto(22),
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        CuentaBancaria otraCuenta =
                gestorCuentas.consultarCuenta(nuevoNumCuenta);

        if (otraCuenta != null
                && !nuevoNumCuenta.equals(numCuentaActual)) {

            mostrarMensaje(
                    gestorIdiomas.getTexto(21),
                    gestorIdiomas.getTexto(22),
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

            mostrarMensaje(
                    gestorIdiomas.getTexto(42),
                    gestorIdiomas.getTexto(43),
                    JOptionPane.INFORMATION_MESSAGE
            );

            dispose();

        } else {

            mostrarMensaje(
                    gestorIdiomas.getTexto(44),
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