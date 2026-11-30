package interfaz;

import datos.GestorCuentas;
import modelo.CuentaBancaria;

public class PruebasGestorCuentas {

    public static void main(String[] args) {

        GestorCuentas gestor = new GestorCuentas();

        CuentaBancaria cuenta1 = new CuentaBancaria(
                "ES001",
                1500.50,
                "Corriente"
        );

        CuentaBancaria cuenta2 = new CuentaBancaria(
                "ES002",
                3000.00,
                "Ahorro"
        );

        System.out.println("===== PRUEBAS CRUD =====\n");

        System.out.println("1. PRUEBAS DE ALTA");

        comprobar(
                "Crear la primera cuenta",
                gestor.altaCuenta(cuenta1)
        );

        comprobar(
                "Crear la segunda cuenta",
                gestor.altaCuenta(cuenta2)
        );

        comprobar(
                "Impedir números de cuenta duplicados",
                !gestor.altaCuenta(
                        new CuentaBancaria("ES001", 500, "Ahorro")
                )
        );


        System.out.println("\n2. PRUEBAS DE CONSULTA");

        CuentaBancaria encontrada =
                gestor.consultarCuenta("ES001");

        comprobar(
                "Consultar una cuenta existente",
                encontrada != null
        );

        comprobar(
                "Comprobar el saldo de la cuenta",
                encontrada != null
                        && encontrada.getSaldo() == 1500.50
        );

        comprobar(
                "Consultar una cuenta inexistente",
                gestor.consultarCuenta("ES999") == null
        );


        System.out.println("\n3. PRUEBAS DE MODIFICACION");

        comprobar(
                "Modificar una cuenta existente",
                gestor.modificarCuenta(
                        "ES001",
                        "ES003",
                        2500.75,
                        "Ahorro"
                )
        );

        CuentaBancaria modificada =
                gestor.consultarCuenta("ES003");

        comprobar(
                "Comprobar el nuevo número de cuenta",
                modificada != null
                        && modificada.getNumCuenta().equals("ES003")
        );

        comprobar(
                "Comprobar el nuevo saldo",
                modificada != null
                        && modificada.getSaldo() == 2500.75
        );

        comprobar(
                "Comprobar el nuevo tipo de cuenta",
                modificada != null
                        && modificada.getTipoCuenta().equals("Ahorro")
        );

        comprobar(
                "Impedir modificar a un número duplicado",
                !gestor.modificarCuenta(
                        "ES002",
                        "ES003",
                        4000,
                        "Corriente"
                )
        );

        comprobar(
                "Impedir modificar una cuenta inexistente",
                !gestor.modificarCuenta(
                        "ES999",
                        "ES004",
                        100,
                        "Ahorro"
                )
        );


        System.out.println("\n4. PRUEBAS DE BAJA");

        comprobar(
                "Eliminar una cuenta existente",
                gestor.bajaCuenta("ES003")
        );

        comprobar(
                "Comprobar que la cuenta ha sido eliminada",
                gestor.consultarCuenta("ES003") == null
        );

        comprobar(
                "Impedir eliminar una cuenta inexistente",
                !gestor.bajaCuenta("ES999")
        );


        System.out.println("\n===== RESULTADO FINAL =====");

        comprobar(
                "Comprobar número de cuentas restantes",
                gestor.obtenerCuentas().size() == 1
        );

        System.out.println("\nTodas las pruebas han finalizado correctamente.");
    }


    private static void comprobar(String descripcion, boolean resultado) {

        if (resultado) {

            System.out.println("[OK] " + descripcion);

        } else {

            System.out.println("[ERROR] " + descripcion);

            throw new AssertionError(
                    "Ha fallado la prueba: " + descripcion
            );
        }
    }
}

