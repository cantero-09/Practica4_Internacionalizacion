package interfaz;

import datos.GestorCuentas;
import datos.GestorDatos;
import modelo.CuentaBancaria;

import javax.swing.*;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        GestorDatos gestorDatos = new GestorDatos();
        GestorCuentas gestorCuentas = new GestorCuentas();

        try {

            for (CuentaBancaria cuenta :
                    gestorDatos.cargarCuentas()) {

                if (!gestorCuentas.altaCuenta(cuenta)) {
                    throw new IOException(
                            "Se ha encontrado una cuenta duplicada."
                    );
                }
            }

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Error al cargar las cuentas: "
                            + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        SwingUtilities.invokeLater(() -> {

            VentanaPrincipal ventana =
                    new VentanaPrincipal(
                            gestorCuentas,
                            gestorDatos
                    );

            ventana.setVisible(true);
        });
    }
}
