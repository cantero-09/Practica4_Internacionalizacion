package modelo;

public class CuenataBancaria  {
    private String tipocuenta;
    private final String numeroCuenta;
    private double saldo;

    public CuenataBancaria(String tipocuenta, String numeroCuenta, double saldo) {
        this.tipocuenta = tipocuenta;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
    }

    public String getTipocuenta() {
        return tipocuenta;
    }

    public void setTipocuenta(String tipocuenta) {
        this.tipocuenta = tipocuenta;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
}
