package org.example;

import org.example.dao.Llavero;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Llavero dao = new Llavero();
        Scanner sc = new Scanner(System.in);
        int opcion = -1;

        System.out.println("Conectando a MongoDB Atlas...");

        while (opcion != 0) {
            System.out.println("\n========================================");
            System.out.println("   SISTEMA DE GESTIÓN DE LLAVES  ");
            System.out.println("========================================");
            System.out.println("1. Cargar datos iniciales");
            System.out.println("2. Ver listado completo de llaves");
            System.out.println("3. Ver préstamos activos");
            System.out.println("4. Buscar llaves por zona");
            System.out.println("0. Salir");
            System.out.println("----------------------------------------");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());

                switch (opcion) {
                    case 1:
                        dao.insertarDatosIniciales();
                        break;
                    case 2:
                        dao.mostrarTodasLasLlaves();
                        break;
                    case 3:
                        dao.mostrarLlavesPrestadas();
                        break;
                    case 4:
                        System.out.print("Escriba el nombre de la zona (ej: Almacen): ");
                        String zona = sc.nextLine();
                        dao.buscarLlavesPorZona(zona);
                        break;
                    case 0:
                        System.out.println("Saliendo del sistema...");
                        break;
                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Por favor, introduzca un número válido.");
            } catch (Exception e) {
                System.out.println("Ocurrió un error inesperado: " + e.getMessage());
            }
        }
        sc.close();
    }
}
