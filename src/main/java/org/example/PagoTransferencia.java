package org.example;

public class PagoTransferencia extends MetodoPago {
    private String numeroCuenta;
    private String banco;

    public PagoTransferencia(String titular, double monto, String numeroCuenta, String banco) {
        super(titular, monto);
        this.numeroCuenta = numeroCuenta;
        this.banco = banco;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public String getBanco() {
        return banco;
    }

    public void setBanco(String banco) {
        this.banco = banco;
    }

    @Override
    public boolean procesarPago() {
        return getMonto() < 10000;
    }

    @Override
    public String generarComprobante() {
        return "Transferencia desde cuenta " + numeroCuenta + " - Banco: " + banco;
    }

    @Override
    public String getTipoMetodo() {
        return "Transferencia";
    }
}
