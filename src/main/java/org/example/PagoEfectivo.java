package org.example;

public class PagoEfectivo extends MetodoPago {
    private double montoRecibido;

    public PagoEfectivo(String titular, double monto, double montoRecibido) {
        super(titular, monto);
        setMontoRecibido(montoRecibido);
    }

    public double getMontoRecibido() {
        return montoRecibido;
    }

    public void setMontoRecibido(double montoRecibido) {
        if (montoRecibido >= getMonto()) {
            this.montoRecibido = montoRecibido;
        }
    }

    public double calcularCambio() {
        return montoRecibido - getMonto();
    }

    @Override
    public boolean procesarPago() {
        return true;
    }

    @Override
    public String generarComprobante() {
        return String.format("Pago en efectivo - Cambio: $%,.2f", calcularCambio());
    }

    @Override
    public String getTipoMetodo() {
        return "Efectivo";
    }
}
