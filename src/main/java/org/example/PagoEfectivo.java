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
    public void mostrarResumen() {
        super.mostrarResumen();
        System.out.printf("Recibido: $%,.2f%n", montoRecibido);
        System.out.printf("Cambio: $%,.2f%n", calcularCambio());
    }

    @Override
    public boolean procesarPago() {
        return true;
    }

    @Override
    public String generarComprobante() {
        return "";
    }

    @Override
    public String getTipoMetodo() {
        return "Efectivo";
    }
}
