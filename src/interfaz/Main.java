package interfaz;

import datos.GestorCuentas;
import datos.GestorDatos;
import internacionalizacion.GestorIdiomas;
import modelo.CuentaBancaria;

import javax.swing.*;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        GestorDatos gestorDatos = new GestorDatos();
        GestorCuentas gestorCuentas = new GestorCuentas();
        GestorIdiomas gestorIdiomas;

        // Cargar el sistema de internacionalización
        try {

            gestorIdiomas = new GestorIdiomas("idiomas.txt");

        } catch (IOException e) {

            // No es posible utilizar la internacionalización
            // si no se puede cargar el propio archivo de idiomas.
            Object[] botones = {"Aceptar"};

            JOptionPane.showOptionDialog(
                    null,
                    "No se ha podido cargar el archivo de idiomas.",
                    "Error",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.ERROR_MESSAGE,
                    null,
                    botones,
                    botones[0]
            );

            return;
        }

        // Cargar las cuentas bancarias
        try {

            for (CuentaBancaria cuenta :
                    gestorDatos.cargarCuentas()) {

                if (!gestorCuentas.altaCuenta(cuenta)) {

                    mostrarMensaje(
                            gestorIdiomas.getTexto(21),
                            gestorIdiomas.getTexto(22),
                            gestorIdiomas
                    );

                    return;
                }
            }

        } catch (IOException e) {

            mostrarMensaje(
                    gestorIdiomas.getTexto(45),
                    gestorIdiomas.getTexto(22),
                    gestorIdiomas
            );

            return;
        }

        // Iniciar la aplicación gráfica
        SwingUtilities.invokeLater(() -> {

            VentanaPrincipal ventana =
                    new VentanaPrincipal(
                            gestorCuentas,
                            gestorDatos,
                            gestorIdiomas
                    );

            ventana.setVisible(true);
        });
    }

    // Mostrar mensajes utilizando el idioma seleccionado
    private static void mostrarMensaje(
            String mensaje,
            String titulo,
            GestorIdiomas gestorIdiomas) {

        Object[] botones = {
                gestorIdiomas.getTexto(15)
        };

        JOptionPane.showOptionDialog(
                null,
                mensaje,
                titulo,
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.ERROR_MESSAGE,
                null,
                botones,
                botones[0]
        );
    }
}