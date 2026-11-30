package interfaz;

import datos.GestorCuentas;
import datos.GestorDatos;
import modelo.CuentaBancaria;

import java.io.IOException;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        GestorDatos gestorDatos = new GestorDatos();
        GestorCuentas gestorCuentas = new GestorCuentas();

        try {

            // Cargar las cuentas del archivo TSV
            ArrayList<CuentaBancaria> cuentasCargadas =
                    gestorDatos.cargarCuentas();

            // Introducirlas en la colección en memoria
            for (CuentaBancaria cuenta : cuentasCargadas) {
                gestorCuentas.altaCuenta(cuenta);
            }

            System.out.println(
                    "Cuentas cargadas: "
                            + gestorCuentas.obtenerCuentas().size()
            );

            // Guardar las cuentas actuales
            gestorDatos.guardarCuentas(
                    gestorCuentas.obtenerCuentas()
            );

            System.out.println(
                    "Cuentas guardadas correctamente."
            );

        } catch (IOException e) {

            System.err.println(
                    "Error al gestionar el archivo TSV: "
                            + e.getMessage()
            );
        }
    }
}

