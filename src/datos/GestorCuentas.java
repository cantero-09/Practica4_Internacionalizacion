package datos;

import modelo.CuentaBancaria;
import java.util.ArrayList;

public class GestorCuentas {

    private final ArrayList<CuentaBancaria> cuentas = new ArrayList<>();

    public boolean altaCuenta(CuentaBancaria cuenta) {

        if (consultarCuenta(cuenta.getNumCuenta()) != null) {
            return false;
        }

        cuentas.add(cuenta);
        return true;
    }

    public boolean bajaCuenta(String numCuenta) {

        CuentaBancaria cuenta = consultarCuenta(numCuenta);

        if (cuenta == null) {
            return false;
        }

        cuentas.remove(cuenta);
        return true;
    }

    public CuentaBancaria consultarCuenta(String numCuenta) {

        for (CuentaBancaria cuenta : cuentas) {

            if (cuenta.getNumCuenta().equals(numCuenta)) {
                return cuenta;
            }
        }

        return null;
    }

    public boolean modificarCuenta(
            String numCuentaActual,
            String nuevoNumCuenta,
            double nuevoSaldo,
            String nuevoTipoCuenta) {

        CuentaBancaria cuenta = consultarCuenta(numCuentaActual);

        if (cuenta == null) {
            return false;
        }

        CuentaBancaria otraCuenta = consultarCuenta(nuevoNumCuenta);

        if (otraCuenta != null && otraCuenta != cuenta) {
            return false;
        }

        cuenta.setNumCuenta(nuevoNumCuenta);
        cuenta.setSaldo(nuevoSaldo);
        cuenta.setTipoCuenta(nuevoTipoCuenta);

        return true;
    }

    public ArrayList<CuentaBancaria> obtenerCuentas() {
        return new ArrayList<>(cuentas);
    }

}
