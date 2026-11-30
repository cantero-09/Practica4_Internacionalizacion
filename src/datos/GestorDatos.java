package datos;

import modelo.CuentaBancaria;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class GestorDatos {

    private static final Path ARCHIVO =
            Paths.get("datos", "cuentas.tsv");

    public ArrayList<CuentaBancaria> cargarCuentas() throws IOException {

        ArrayList<CuentaBancaria> cuentas = new ArrayList<>();

        Files.createDirectories(ARCHIVO.getParent());

        if (!Files.exists(ARCHIVO)) {
            Files.createFile(ARCHIVO);
            return cuentas;
        }

        try (BufferedReader lector = Files.newBufferedReader(
                ARCHIVO, StandardCharsets.UTF_8)) {

            String linea;
            int numeroLinea = 0;

            while ((linea = lector.readLine()) != null) {

                numeroLinea++;

                if (linea.isBlank()) {
                    continue;
                }

                String[] campos = linea.split("\t", -1);

                if (campos.length != 3) {
                    throw new IOException(
                            "Formato incorrecto en la línea " + numeroLinea
                    );
                }

                String numCuenta = campos[0].trim();
                String saldoTexto = campos[1].trim();
                String tipoCuenta = campos[2].trim();

                if (numCuenta.isEmpty()
                        || saldoTexto.isEmpty()
                        || tipoCuenta.isEmpty()) {

                    throw new IOException(
                            "Hay campos vacíos en la línea " + numeroLinea
                    );
                }

                double saldo;

                try {
                    saldo = Double.parseDouble(saldoTexto);
                } catch (NumberFormatException e) {
                    throw new IOException(
                            "Saldo incorrecto en la línea " + numeroLinea,
                            e
                    );
                }

                for (CuentaBancaria cuenta : cuentas) {

                    if (cuenta.getNumCuenta().equals(numCuenta)) {
                        throw new IOException(
                                "Número de cuenta duplicado en la línea "
                                        + numeroLinea
                        );
                    }
                }

                cuentas.add(
                        new CuentaBancaria(numCuenta, saldo, tipoCuenta)
                );
            }
        }

        return cuentas;
    }

    public void guardarCuentas(
            List<CuentaBancaria> cuentas) throws IOException {

        Files.createDirectories(ARCHIVO.getParent());

        try (BufferedWriter escritor = Files.newBufferedWriter(
                ARCHIVO,
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING,
                StandardOpenOption.WRITE)) {

            for (CuentaBancaria cuenta : cuentas) {

                String linea =
                        cuenta.getNumCuenta() + "\t"
                                + Double.toString(cuenta.getSaldo()) + "\t"
                                + cuenta.getTipoCuenta();

                escritor.write(linea);
                escritor.newLine();
            }
        }
    }
}
