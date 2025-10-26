package com.daniela.vehiculo;
/*
* Autor : Daniela Maldonado
* Fecha y version: 26/10/2025 version 1.0
* la clase Main es en donde vamos a poner el menu
* donde vamos a conectar con todas nuestras clases y sus acciones */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Vehiculo vehiculo = null;
        int opcion;
// Menu //
        System.out.println(" ==== MENÚ DE LOS VEHÍCULOS ==== ");

        do {
            System.out.println("1. Seleccionar un vehículo");
            System.out.println("2. Acelerar vehículo");
            System.out.println("3. Frenar vehículo");
            System.out.println("4. Calcular revoluciones del motor");
            System.out.println("5. Recomendar velocidad (solo acuático)");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
// para seleccionar un vehiculo//
            switch (opcion) {
                case 1:
                    System.out.println("Seleccione tipo de vehículo:");
                    System.out.println("1. Terrestre");
                    System.out.println("2. Acuático");
                    int tipo = sc.nextInt();
                    System.out.println("Vehiculo seleccionado exitosamente");
                    System.out.print("Ingrese velocidad actual: ");
                    int va = sc.nextInt();
                    System.out.print("Ingrese velocidad máxima: ");
                    int vm = sc.nextInt();

                    if (tipo == 1) {
                        vehiculo = new Terrestre(va, vm);
                        System.out.println("Vehículo terrestre creado.");
                    } else if (tipo == 2) {
                        vehiculo = new Acuatico(va, vm);
                        System.out.println("Vehículo acuático creado.");
                    } else {
                        System.out.println("Opción inválida.");
                    }
                    break;

                case 2:
                    if (vehiculo != null) {
                        System.out.print("Ingrese velocidad a acelerar (km/h): ");
                        int vel = sc.nextInt();
                        vehiculo.acelerar(vel);
                        System.out.println("El vehiculo acelero : " + vel);
                    } else {
                        System.out.println("Primero debes seleccionar un vehículo.");
                    }
                    break;

                case 3:
                    if (vehiculo != null) {
                        System.out.print("Ingrese velocidad a frenar (km/h): ");
                        int vel = sc.nextInt();
                        vehiculo.frenar(vel);
                        System.out.println("El vehiculo freno : " + vel);
                    } else {
                        System.out.println("Primero debes seleccionar un vehículo.");
                    }
                    break;

                case 4:
                    if (vehiculo instanceof Motor) {
                        System.out.print("Ingrese fuerza del motor: ");
                        int fuerza = sc.nextInt();
                        System.out.print("Ingrese radio del motor: ");
                        int radio = sc.nextInt();
                        int rev = ((Motor) vehiculo).calcularRevolucionMotor(fuerza, radio);
                        System.out.println("Revoluciones del motor: " + rev);
                    } else {
                        System.out.println("Este vehículo no tiene motor.");
                    }
                    break;

                case 5:
                    if (vehiculo instanceof Vela) {
                        System.out.print("Ingrese velocidad del viento: ");
                        int viento = sc.nextInt();
                        ((Vela) vehiculo).recomendarVelocidad(viento);
                        System.out.println("Velocidad recomendada aplicada.");
                    } else {
                        System.out.println("Este vehículo no tiene vela.");
                    }
                    break;

                case 6:
                    if (vehiculo != null) {
                        vehiculo.imprimir();
                    } else {
                        System.out.println("Primero debes seleccionar un vehículo.");
                    }
                    break;

                case 0:
                    System.out.println("Saliendo del programa");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}