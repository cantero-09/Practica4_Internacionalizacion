package interfaz;

import datos.GestorCuentas;
import datos.GestorDatos;
import modelo.CuentaBancaria;

import java.io.IOException;
import java.util.ArrayList;

public class PruebasPersistencia {

    private static final String NUM_INICIAL = "PRUEBA-IPO-001";
    private static final String NUM_MODIFICADO = "PRUEBA-IPO-002";

    public static void main(String[] args) {

        GestorDatos gestorDatos = new GestorDatos();

        try {

            System.out.println("===== PRUEBAS DE PERSISTENCIA =====\n");

            GestorCuentas gestor = cargarGestor(gestorDatos);

            System.out.println(
                    "Cuentas iniciales: "
                            + gestor.obtenerCuentas().size()
            );

            comprobar(
                    "Los números de prueba están disponibles",
                    gestor.consultarCuenta(NUM_INICIAL) == null
                            && gestor.consultarCuenta(NUM_MODIFICADO) == null
            );


            System.out.println("\n1. PRUEBA DE ALTA Y GUARDADO");

            CuentaBancaria nuevaCuenta = new CuentaBancaria(
                    NUM_INICIAL,
                    1500.50,
                    "Corriente"
            );

            comprobar(
                    "Dar de alta una cuenta",
                    gestor.altaCuenta(nuevaCuenta)
            );

            gestorDatos.guardarCuentas(gestor.obtenerCuentas());


            System.out.println("\n2. PRUEBA DE RECUPERACION DEL ALTA");

            GestorCuentas gestorRecargado =
                    cargarGestor(gestorDatos);

            CuentaBancaria cuentaRecuperada =
                    gestorRecargado.consultarCuenta(NUM_INICIAL);

            comprobar(
                    "Recuperar la cuenta desde el TSV",
                    cuentaRecuperada != null
            );

            comprobar(
                    "Recuperar correctamente el saldo",
                    cuentaRecuperada != null
                            && cuentaRecuperada.getSaldo() == 1500.50
            );


            System.out.println("\n3. PRUEBA DE MODIFICACION Y GUARDADO");

            comprobar(
                    "Modificar la cuenta recuperada",
                    gestorRecargado.modificarCuenta(
                            NUM_INICIAL,
                            NUM_MODIFICADO,
                            2500.75,
                            "Ahorro"
                    )
            );

            gestorDatos.guardarCuentas(
                    gestorRecargado.obtenerCuentas()
            );


            System.out.println("\n4. PRUEBA DE RECUPERACION DE LA MODIFICACION");

            GestorCuentas gestorTrasModificar =
                    cargarGestor(gestorDatos);

            CuentaBancaria cuentaModificada =
                    gestorTrasModificar.consultarCuenta(NUM_MODIFICADO);

            comprobar(
                    "Recuperar el nuevo número de cuenta",
                    cuentaModificada != null
            );

            comprobar(
                    "Recuperar el nuevo saldo",
                    cuentaModificada != null
                            && cuentaModificada.getSaldo() == 2500.75
            );

            comprobar(
                    "Recuperar el nuevo tipo de cuenta",
                    cuentaModificada != null
                            && cuentaModificada.getTipoCuenta().equals("Ahorro")
            );


            System.out.println("\n5. PRUEBA DE BAJA Y GUARDADO");

            comprobar(
                    "Eliminar la cuenta modificada",
                    gestorTrasModificar.bajaCuenta(NUM_MODIFICADO)
            );

            gestorDatos.guardarCuentas(
                    gestorTrasModificar.obtenerCuentas()
            );


            System.out.println("\n6. PRUEBA DE RECUPERACION DE LA BAJA");

            GestorCuentas gestorFinal =
                    cargarGestor(gestorDatos);

            comprobar(
                    "La cuenta eliminada ya no existe en el TSV",
                    gestorFinal.consultarCuenta(NUM_MODIFICADO) == null
            );

            System.out.println("\n===== RESULTADO FINAL =====");
            System.out.println("Todas las pruebas han finalizado correctamente.");

        } catch (IOException e) {

            System.err.println(
                    "Error durante las pruebas: " + e.getMessage()
            );

            e.printStackTrace();
        }
    }


    private static GestorCuentas cargarGestor(
            GestorDatos gestorDatos) throws IOException {

        GestorCuentas gestor = new GestorCuentas();

        ArrayList<CuentaBancaria> cuentas =
                gestorDatos.cargarCuentas();

        for (CuentaBancaria cuenta : cuentas) {

            if (!gestor.altaCuenta(cuenta)) {
                throw new IOException(
                        "Se ha encontrado un número de cuenta duplicado."
                );
            }
        }

        return gestor;
    }


    private static void comprobar(
            String descripcion,
            boolean resultado) {

        if (resultado) {

            System.out.println("[OK] " + descripcion);

        } else {

            System.out.println("[ERROR] " + descripcion);

            throw new AssertionError(descripcion);
        }
    }
}
