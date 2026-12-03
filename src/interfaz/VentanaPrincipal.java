
package interfaz;

import datos.GestorCuentas;
import datos.GestorDatos;
import internacionalizacion.GestorIdiomas;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;

public class VentanaPrincipal extends JFrame {

    private final GestorCuentas gestorCuentas;
    private final GestorDatos gestorDatos;
    private final GestorIdiomas gestorIdiomas;

    // Menús
    private JMenu menuArchivo;
    private JMenu menuCuentas;
    private JMenu menuIdioma;

    // Opciones de los menús
    private JMenuItem opcionSalir;
    private JMenuItem opcionAlta;
    private JMenuItem opcionBaja;
    private JMenuItem opcionConsulta;
    private JMenuItem opcionModificacion;

    // Componentes visuales
    private JLabel etiquetaBienvenida;
    private JLabel etiquetaImagen;
    private JLabel etiquetaBandera;

    public VentanaPrincipal(
            GestorCuentas gestorCuentas,
            GestorDatos gestorDatos,
            GestorIdiomas gestorIdiomas) {

        this.gestorCuentas = gestorCuentas;
        this.gestorDatos = gestorDatos;
        this.gestorIdiomas = gestorIdiomas;

        setSize(700, 450);
        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                WindowConstants.DO_NOTHING_ON_CLOSE
        );

        crearMenu();
        crearContenido();
        actualizarIdioma();

        // Guardar los datos al cerrar
        addWindowListener(new WindowAdapter() {

            @Override
            public void windowClosing(WindowEvent e) {
                guardarYCerrar();
            }
        });
    }

    // Crear los menús
    private void crearMenu() {

        JMenuBar barraMenu = new JMenuBar();

        menuArchivo = new JMenu();
        menuCuentas = new JMenu();
        menuIdioma = new JMenu();

        opcionSalir = new JMenuItem();
        opcionAlta = new JMenuItem();
        opcionBaja = new JMenuItem();
        opcionConsulta = new JMenuItem();
        opcionModificacion = new JMenuItem();

        // Menú Archivo
        opcionSalir.addActionListener(e -> guardarYCerrar());

        menuArchivo.add(opcionSalir);

        // Menú Cuentas
        menuCuentas.add(opcionAlta);
        menuCuentas.add(opcionBaja);
        menuCuentas.add(opcionConsulta);
        menuCuentas.add(opcionModificacion);

        // Acciones de las operaciones
        opcionAlta.addActionListener(e -> {

            VentanaAlta ventana = new VentanaAlta(
                    this,
                    gestorCuentas,
                    gestorIdiomas
            );

            ventana.setVisible(true);
        });

        opcionBaja.addActionListener(e -> {

            VentanaBaja ventana = new VentanaBaja(
                    this, gestorCuentas, gestorIdiomas
            );

            ventana.setVisible(true);
        });

        opcionConsulta.addActionListener(e -> {

            VentanaConsulta ventana = new VentanaConsulta(
                    this, gestorCuentas, gestorIdiomas
            );

            ventana.setVisible(true);
        });

        opcionModificacion.addActionListener(e -> {

            VentanaModificacion ventana =
                    new VentanaModificacion(
                            this, gestorCuentas, gestorIdiomas
                    );

            ventana.setVisible(true);
        });

        barraMenu.add(menuArchivo);
        barraMenu.add(menuCuentas);
        barraMenu.add(menuIdioma);

        setJMenuBar(barraMenu);
    }

    // Crear el contenido central de la ventana
    private void crearContenido() {

        JPanel panelPrincipal = new JPanel(new BorderLayout());

        // Bandera del idioma activo
        etiquetaBandera = new JLabel();

        JPanel panelSuperior = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        panelSuperior.add(etiquetaBandera);

        // Imagen de bienvenida
        etiquetaImagen = new JLabel();
        etiquetaImagen.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        // Texto de bienvenida
        etiquetaBienvenida = new JLabel(
                "",
                SwingConstants.CENTER
        );

        JPanel panelCentral = new JPanel(new BorderLayout());

        panelCentral.add(etiquetaImagen, BorderLayout.CENTER);
        panelCentral.add(etiquetaBienvenida, BorderLayout.SOUTH);

        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        panelPrincipal.add(panelCentral, BorderLayout.CENTER);

        add(panelPrincipal);
    }

    // Actualizar los elementos según el idioma seleccionado
    private void actualizarIdioma() {

        setTitle(gestorIdiomas.getTexto(1));

        menuArchivo.setText(gestorIdiomas.getTexto(2));
        menuCuentas.setText(gestorIdiomas.getTexto(3));
        menuIdioma.setText(gestorIdiomas.getTexto(4));

        opcionSalir.setText(gestorIdiomas.getTexto(5));

        opcionAlta.setText(gestorIdiomas.getTexto(6));
        opcionBaja.setText(gestorIdiomas.getTexto(7));
        opcionConsulta.setText(gestorIdiomas.getTexto(8));

        opcionModificacion.setText(
                gestorIdiomas.getTexto(9)
        );

        etiquetaBienvenida.setText(
                gestorIdiomas.getTexto(10)
        );

        // Actualizar las opciones del menú Idioma
        actualizarMenuIdiomas();

        // Actualizar las imágenes
        actualizarImagenes();
    }

    // Crear las opciones de idioma dinámicamente
    private void actualizarMenuIdiomas() {

        menuIdioma.removeAll();

        for (int i = 0;
             i < gestorIdiomas.getNumeroIdiomas();
             i++) {

            final int posicion = i;

            JMenuItem opcionIdioma = new JMenuItem(
                    gestorIdiomas.getTexto(i, 0)
            );

            opcionIdioma.addActionListener(e -> {

                String codigo =
                        gestorIdiomas.getCodigoIdioma(posicion);

                if (gestorIdiomas.seleccionarIdioma(codigo)) {
                    actualizarIdioma();
                }
            });

            menuIdioma.add(opcionIdioma);
        }
    }

    // Actualizar la bandera y la imagen internacionalizada
    private void actualizarImagenes() {

        try {

            etiquetaBandera.setIcon(
                    gestorIdiomas.getImagen(0)
            );

            etiquetaImagen.setIcon(
                    gestorIdiomas.getImagen(1)
            );

        } catch (IOException e) {

            System.err.println(
                    "Error al cargar las imágenes: "
                            + e.getMessage()
            );
        }
    }

    // Guardar los datos antes de cerrar
    private void guardarYCerrar() {

        try {

            gestorDatos.guardarCuentas(
                    gestorCuentas.obtenerCuentas()
            );

            dispose();

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
