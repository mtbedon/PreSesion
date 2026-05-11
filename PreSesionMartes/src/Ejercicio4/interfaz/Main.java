package Ejercicio4.interfaz;

import Ejercicio4.negocio.SensorTemperatura;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        SensorTemperatura[] sensores =
                new SensorTemperatura[2];

        for(int i = 0; i < sensores.length; i++) {

            System.out.println("===== SENSOR "
                    + (i + 1) + " =====");

            System.out.print("Ingrese ID del sensor: ");
            String id = sc.nextLine();

            System.out.print("Ingrese valor actual: ");
            double valor = Double.parseDouble(sc.nextLine());


            System.out.print("Ingrese unidad: ");
            String unidad = sc.nextLine();

            sensores[i] =
                    new SensorTemperatura(
                            id,
                            valor,
                            unidad
                    );

            System.out.println();
        }

        System.out.println("===== LECTURAS =====");

        for(int i = 0; i < sensores.length; i++) {

            sensores[i].mostrarLectura();
        }
    }
}