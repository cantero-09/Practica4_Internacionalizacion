package interfaz;

import datos.GestorCuentas;
import internacionalizacion.GestorIdiomas;
import modelo.CuentaBancaria;

import javax.swing.*;
import java.awt.*;

public class VentanaConsulta extends JDialog {

    private final GestorCuentas gestorCuentas;
    private final GestorIdiomas gestorIdiomas;

    private JTextField campoNumCuenta;
    private JTextField campoSaldo;
    private JTextField campoTipoCuenta;

    public VentanaConsulta(
            JFrame ventanaPrincipal,
            GestorCuentas gestorCuentas,
            GestorIdiomas gestorIdiomas) {

        super(ventanaPrincipal, "", true);

        this.gestorCuentas = gestorCuentas;
        this.gestorIdiomas = gestorIdiomas;

        setTitle(gestorIdiomas.getTexto(34));

        setSize(430, 230);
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

        // Etiquetas traducidas
        JLabel etiquetaNumCuenta =
                new JLabel(gestorIdiomas.getTexto(12));

        JLabel etiquetaSaldo =
                new JLabel(gestorIdiomas.getTexto(13));

        JLabel etiquetaTipoCuenta =
                new JLabel(gestorIdiomas.getTexto(14));

        // Campos de texto
        campoNumCuenta = new JTextField();
        campoSaldo = new JTextField();
        campoTipoCuenta = new JTextField();

        // Los campos de resultados no se pueden modificar
        campoSaldo.setEditable(false);
        campoTipoCuenta.setEditable(false);

        // Incorporar elementos al formulario
        panelFormulario.add(etiquetaNumCuenta);
        panelFormulario.add(campoNumCuenta);

        panelFormulario.add(etiquetaSaldo);
        panelFormulario.add(campoSaldo);

        panelFormulario.add(etiquetaTipoCuenta);
        panelFormulario.add(campoTipoCuenta);

        // Panel de botones
        JPanel panelBotones = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        JButton botonConsultar = new JButton(
                gestorIdiomas.getTexto(35)
        );

        JButton botonCerrar = new JButton(
                gestorIdiomas.getTexto(36)
        );

        botonConsultar.addActionListener(e -> consultarCuenta());

        botonCerrar.addActionListener(e -> dispose());

        panelBotones.add(botonConsultar);
        panelBotones.add(botonCerrar);

        // Incorporar los paneles a la ventana
        setLayout(new BorderLayout());

        add(panelFormulario, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }

    // Consultar una cuenta bancaria
    private void consultarCuenta() {

        String numCuenta =
                campoNumCuenta.getText().trim();

        // Limpiar los resultados anteriores
        campoSaldo.setText("");
        campoTipoCuenta.setText("");

        // Comprobar que se ha introducido un número
        if (numCuenta.isEmpty()) {

            mostrarMensaje(
                    gestorIdiomas.getTexto(25),
                    gestorIdiomas.getTexto(22),
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        // Buscar la cuenta en memoria
        CuentaBancaria cuenta =
                gestorCuentas.consultarCuenta(numCuenta);

        // Comprobar si existe
        if (cuenta == null) {

            mostrarMensaje(
                    gestorIdiomas.getTexto(26),
                    gestorIdiomas.getTexto(22),
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        // Mostrar los datos encontrados
        campoSaldo.setText(
                Double.toString(cuenta.getSaldo())
        );

        campoTipoCuenta.setText(
                cuenta.getTipoCuenta()
        );
    }

    // Mostrar mensajes con el botón traducido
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