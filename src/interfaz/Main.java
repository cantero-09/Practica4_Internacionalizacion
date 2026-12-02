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

        try {

            // Cargar las cuentas bancarias
            for (CuentaBancaria cuenta :
                    gestorDatos.cargarCuentas()) {

                if (!gestorCuentas.altaCuenta(cuenta)) {
                    throw new IOException(
                            "Se ha encontrado una cuenta duplicada."
                    );
                }
            }

            // Cargar los idiomas
            gestorIdiomas = new GestorIdiomas("idiomas.txt");

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        // Iniciar la aplicación gráfica
        GestorIdiomas idiomasFinal = gestorIdiomas;

        SwingUtilities.invokeLater(() -> {

            VentanaPrincipal ventana =
                    new VentanaPrincipal(
                            gestorCuentas,
                            gestorDatos,
                            idiomasFinal
                    );

            ventana.setVisible(true);
        });
    }
}
