package org.example;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<MetodoPago> pagos = new ArrayList<>();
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
                    pagos.add(new PagoTarjeta(titular, monto, numTarjeta, banco));
                } else if (opcion == 2) {
                    System.out.print("Monto recibido: ");
                    double recibido = sc.nextDouble();
                    sc.nextLine();
                    pagos.add(new PagoEfectivo(titular, monto, recibido));
                } else if (opcion == 3) {
                    System.out.print("Numero de cuenta: ");
                    String cuenta = sc.nextLine();
                    System.out.print("Banco: ");
                    String banco = sc.nextLine();
                    pagos.add(new PagoTransferencia(titular, monto, cuenta, banco));
                }
                System.out.println("Pago agregado correctamente.");

            } else if (opcion == 4) {
                int aprobados = 0;
                int rechazados = 0;
                double montoAprobado = 0;
                double montoRechazado = 0;

                Map<String, Double> montosPorMetodo = new LinkedHashMap<>();
                montosPorMetodo.put("Tarjeta", 0.0);
                montosPorMetodo.put("Efectivo", 0.0);
                montosPorMetodo.put("Transferencia", 0.0);

                System.out.println("\n=== PROCESANDO PAGOS ===\n");

                for (int i = 0; i < pagos.size(); i++) {
                    MetodoPago actual = pagos.get(i);
                    System.out.println("Pago " + (i + 1) + ": " + actual.getTipoMetodo());
                    actual.mostrarResumen();

                    if (actual.procesarPago()) {
                        System.out.println("Estado: APROBADO");
                        String comprobante = actual.generarComprobante();
                        if (!comprobante.isEmpty()) {
                            System.out.println("Comprobante: " + comprobante);
                        }
                        aprobados++;
                        montoAprobado += actual.getMonto();

                        String tipo = actual.getTipoMetodo();
                        montosPorMetodo.put(tipo, montosPorMetodo.get(tipo) + actual.getMonto());
                    } else {
                        System.out.println("Estado: RECHAZADO (Monto excede limite)");
                        rechazados++;
                        montoRechazado += actual.getMonto();
                    }
                    System.out.println("------------------------------\n");
                }

                System.out.println("=== RESUMEN ===");
                System.out.println("Total pagos procesados: " + pagos.size());
                System.out.printf("Pagos aprobados: %d ($%,.2f)%n", aprobados, montoAprobado);
                System.out.printf("Pagos rechazados: %d ($%,.2f)%n%n", rechazados, montoRechazado);

                System.out.println("Monto por tipo de metodo:");
                for (Map.Entry<String, Double> entry : montosPorMetodo.entrySet()) {
                    System.out.printf("- %s: $%,.2f%n", entry.getKey(), entry.getValue());
                }
            } else if (opcion != 5) {
                System.out.println("Opcion invalida.");
            }

        } while (opcion != 5);

        sc.close();
    }
}