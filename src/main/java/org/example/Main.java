package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MetodoPago[] pagos = new MetodoPago[20];
        int totalRegistrados = 0;
        int opcion;

        do {
            System.out.println("\n=== MENU SISTEMA DE PAGOS ===");
            System.out.println("1. Registrar Pago con Tarjeta");
            System.out.println("2. Registrar Pago en Efectivo");
            System.out.println("3. Registrar Pago por Transferencia");
            System.out.println("4. Procesar pagos y ver resumen");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            if (opcion >= 1 && opcion <= 3) {
                if (totalRegistrados >= pagos.length) {
                    System.out.println("Limite de pagos alcanzado.");
                    continue;
                }

                System.out.print("Titular: ");
                String titular = sc.nextLine();
                System.out.print("Monto: ");
                double monto = sc.nextDouble();
                sc.nextLine();

                if (opcion == 1) {
                    System.out.print("Ultimos 4 digitos de tarjeta: ");
                    String numTarjeta = sc.nextLine();
                    System.out.print("Banco: ");
                    String banco = sc.nextLine();
                    pagos[totalRegistrados++] = new PagoTarjeta(titular, monto, numTarjeta, banco);
                } else if (opcion == 2) {
                    System.out.print("Monto recibido: ");
                    double recibido = sc.nextDouble();
                    sc.nextLine();
                    pagos[totalRegistrados++] = new PagoEfectivo(titular, monto, recibido);
                } else if (opcion == 3) {
                    System.out.print("Numero de cuenta: ");
                    String cuenta = sc.nextLine();
                    System.out.print("Banco: ");
                    String banco = sc.nextLine();
                    pagos[totalRegistrados++] = new PagoTransferencia(titular, monto, cuenta, banco);
                }
                System.out.println("Pago agregado correctamente.");

            } else if (opcion == 4) {
                int aprobados = 0;
                int rechazados = 0;
                double montoAprobado = 0;
                double montoRechazado = 0;
                double totalTarjeta = 0;
                double totalEfectivo = 0;
                double totalTransferencia = 0;

                System.out.println("\n=== PROCESANDO PAGOS ===\n");

                for (int i = 0; i < totalRegistrados; i++) {
                    MetodoPago actual = pagos[i];
                    System.out.println("Pago " + (i + 1) + ": " + actual.getTipoMetodo());
                    actual.mostrarResumen();

                    if (actual instanceof PagoEfectivo) {
                        PagoEfectivo pe = (PagoEfectivo) actual;
                        System.out.printf("Recibido: $%,.2f%n", pe.getMontoRecibido());
                        System.out.printf("Cambio: $%,.2f%n", pe.calcularCambio());
                    }

                    if (actual.procesarPago()) {
                        System.out.println("Estado: APROBADO");
                        if (!(actual instanceof PagoEfectivo)) {
                            System.out.println("Comprobante: " + actual.generarComprobante());
                        }
                        aprobados++;
                        montoAprobado += actual.getMonto();

                        if (actual.getTipoMetodo().equals("Tarjeta")) {
                            totalTarjeta += actual.getMonto();
                        } else if (actual.getTipoMetodo().equals("Efectivo")) {
                            totalEfectivo += actual.getMonto();
                        } else if (actual.getTipoMetodo().equals("Transferencia")) {
                            totalTransferencia += actual.getMonto();
                        }
                    } else {
                        System.out.println("Estado: RECHAZADO (Monto excede limite)");
                        rechazados++;
                        montoRechazado += actual.getMonto();
                    }
                    System.out.println("------------------------------\n");
                }

                System.out.println("=== RESUMEN ===");
                System.out.println("Total pagos procesados: " + totalRegistrados);
                System.out.printf("Pagos aprobados: %d ($%,.2f)%n", aprobados, montoAprobado);
                System.out.printf("Pagos rechazados: %d ($%,.2f)%n%n", rechazados, montoRechazado);

                System.out.println("Monto por tipo de metodo:");
                System.out.printf("- Tarjeta: $%,.2f%n", totalTarjeta);
                System.out.printf("- Efectivo: $%,.2f%n", totalEfectivo);
                System.out.printf("- Transferencia: $%,.2f%n", totalTransferencia);
            } else if (opcion != 5) {
                System.out.println("Opcion invalida.");
            }

        } while (opcion != 5);

        sc.close();
    }
}