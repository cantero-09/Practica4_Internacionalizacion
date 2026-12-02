package interfaz;

import datos.GestorCuentas;
import datos.GestorDatos;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;

public class VentanaPrincipal extends JFrame {

    private final GestorCuentas gestorCuentas;
    private final GestorDatos gestorDatos;

    public VentanaPrincipal(
            GestorCuentas gestorCuentas,
            GestorDatos gestorDatos) {

        this.gestorCuentas = gestorCuentas;
        this.gestorDatos = gestorDatos;

        // Configuración de la ventana principal
        setTitle("Gestión de cuentas bancarias");
        setSize(700, 450);
        setLocationRelativeTo(null);

        // Evitar cerrar sin guardar los datos
        setDefaultCloseOperation(
                WindowConstants.DO_NOTHING_ON_CLOSE
        );

        // Crear la barra de menús
        crearMenu();

        // Crear el contenido central
        crearContenido();

        // Gestionar el cierre de la ventana
        addWindowListener(new WindowAdapter() {

            @Override
            public void windowClosing(WindowEvent e) {
                guardarYCerrar();
            }
        });
    }

    // Crear los menús de la aplicación
    private void crearMenu() {

        JMenuBar barraMenu = new JMenuBar();

        // Menú Archivo
        JMenu menuArchivo = new JMenu("Archivo");

        JMenuItem opcionSalir = new JMenuItem("Salir");

        opcionSalir.addActionListener(e -> guardarYCerrar());

        menuArchivo.add(opcionSalir);

        // Menú Cuentas
        JMenu menuCuentas = new JMenu("Cuentas");

        JMenuItem opcionAlta = new JMenuItem("Alta");
        JMenuItem opcionBaja = new JMenuItem("Baja");
        JMenuItem opcionConsulta = new JMenuItem("Consulta");
        JMenuItem opcionModificacion =
                new JMenuItem("Modificación");

        opcionAlta.addActionListener(e -> {

            VentanaAlta ventanaAlta =
                    new VentanaAlta(this, gestorCuentas);

            ventanaAlta.setVisible(true);

        });

        opcionBaja.addActionListener(e -> {

            VentanaBaja ventanaBaja =
                    new VentanaBaja(this, gestorCuentas);

            ventanaBaja.setVisible(true);

        });

        opcionConsulta.addActionListener(e -> {

            VentanaConsulta ventanaConsulta =
                    new VentanaConsulta(this, gestorCuentas);

            ventanaConsulta.setVisible(true);

        });

        opcionModificacion.addActionListener(e -> {

            VentanaModificacion ventanaModificacion =
                    new VentanaModificacion(this, gestorCuentas);

            ventanaModificacion.setVisible(true);

        });

        menuCuentas.add(opcionAlta);
        menuCuentas.add(opcionBaja);
        menuCuentas.add(opcionConsulta);
        menuCuentas.add(opcionModificacion);

        // Incorporar los menús a la barra
        barraMenu.add(menuArchivo);
        barraMenu.add(menuCuentas);

        setJMenuBar(barraMenu);
    }

    // Crear el contenido central
    private void crearContenido() {

        JPanel panelPrincipal = new JPanel(new BorderLayout());

        JLabel mensaje = new JLabel(
                "Seleccione una operación del menú Cuentas",
                SwingConstants.CENTER
        );

        panelPrincipal.add(mensaje, BorderLayout.CENTER);

        add(panelPrincipal);
    }

    // Guardar los registros antes de cerrar
    private void guardarYCerrar() {

        try {

            gestorDatos.guardarCuentas(
                    gestorCuentas.obtenerCuentas()
            );

            dispose();

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "No se pudieron guardar los datos: "
                            + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}

