package com.mycompany.recuperacionwilliam;

import java.util.Scanner;

public class RecuperacionWilliam {

    private static Scanner input = new Scanner(System.in);

    // Pide un entero y repite hasta que sea mayor que 0
    public static int leerEnteroPositivo(String mensaje) {
        int valor;
        do {
            System.out.print(mensaje);
            while (!input.hasNextInt()) {
                System.out.println("Entrada inválida. Debe ser un número entero.");
                input.next();
                System.out.print(mensaje);
            }
            valor = input.nextInt();
            if (valor <= 0) {
                System.out.println("El valor debe ser mayor que 0.");
            }
        } while (valor <= 0);
        return valor;
    }

    // Retorna la tarifa por hora según el tipo de vehículo
    public static double obtenerTarifa(int tipoVehiculo) {
        double tarifa;
        switch (tipoVehiculo) {
            case 1:
                tarifa = 3000;
                break;
            case 2:
                tarifa = 1500;
                break;
            case 3:
                tarifa = 5000;
                break;
            default:
                tarifa = 0;
        }
        return tarifa;
    }

    // Calcula el pago; aplica recargo del 10% si supera 8 horas
    public static double calcularPago(double tarifa, int horas) {
        double total = tarifa * horas;
        if (horas > 8) {
            total = total + total * 0.10;
        }
        return total;
    }

    // Verifica que el tipo sea 1, 2 o 3
    public static boolean esTipoValido(int tipoVehiculo) {
        return tipoVehiculo >= 1 && tipoVehiculo <= 3;
    }

    public static void main(String[] args) {
        double totalRecaudado = 0;
        int registrados = 0;

        int cantidad = leerEnteroPositivo("Ingrese la cantidad de vehículos: ");

        for (int i = 1; i <= cantidad; i++) {
            System.out.println("\nVehículo " + i);

            System.out.print("Tipo (1=auto, 2=moto, 3=camioneta): ");
            int tipo = input.nextInt();

            if (esTipoValido(tipo)) {
                int horas = leerEnteroPositivo("Horas de permanencia: ");
                double tarifa = obtenerTarifa(tipo);
                double pago = calcularPago(tarifa, horas);

                System.out.println("Valor a pagar: $" + pago);
                totalRecaudado += pago;
                registrados++;
            } else {
                System.out.println("Tipo de vehículo inválido. No se realiza el cobro.");
            }
        }

        System.out.println("\nTotal recaudado: $" + totalRecaudado);
        System.out.println("Vehículos registrados: " + registrados);
    }
}