
package interfaz;

import datos.GestorCuentas;
import modelo.CuentaBancaria;

import javax.swing.*;
import java.awt.*;

public class VentanaConsulta extends JDialog {

    private final GestorCuentas gestorCuentas;

    private JTextField campoNumCuenta;
    private JTextField campoSaldo;
    private JTextField campoTipoCuenta;

    public VentanaConsulta(
            JFrame ventanaPrincipal,
            GestorCuentas gestorCuentas) {

        super(ventanaPrincipal, "Consulta de cuenta bancaria", true);

        this.gestorCuentas = gestorCuentas;

        // Configuración de la ventana
        setSize(430, 230);
        setResizable(false);
        setLocationRelativeTo(ventanaPrincipal);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        crearFormulario();
    }

    // Crear los componentes de la ventana
    private void crearFormulario() {

        JPanel panelFormulario = new JPanel(
                new GridLayout(3, 2, 8, 10)
        );

        panelFormulario.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 10, 15)
        );

        // Etiquetas
        JLabel etiquetaNumCuenta =
                new JLabel("Número de cuenta:");

        JLabel etiquetaSaldo =
                new JLabel("Saldo:");

        JLabel etiquetaTipoCuenta =
                new JLabel("Tipo de cuenta:");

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

        JButton botonConsultar = new JButton("Consultar");
        JButton botonCerrar = new JButton("Cerrar");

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

            JOptionPane.showMessageDialog(
                    this,
                    "Debes introducir un número de cuenta.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        // Buscar la cuenta en memoria
        CuentaBancaria cuenta =
                gestorCuentas.consultarCuenta(numCuenta);

        // Comprobar si existe
        if (cuenta == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "No existe ninguna cuenta con ese número.",
                    "Error",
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
}
