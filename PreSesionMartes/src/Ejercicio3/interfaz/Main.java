package Ejercicio3.interfaz;

import Ejercicio3.negocio.RegistroIP;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        RegistroIP[] registros = new RegistroIP[2];

        for(int i = 0; i < registros.length; i++) {

            System.out.println("===== REGISTRO " + (i + 1) + " =====");

            System.out.print("Ingrese direccion IP: ");
            String ip = sc.nextLine();

            System.out.print("Ingrese hora de acceso: ");
            String hora = sc.nextLine();

            System.out.print("Acceso permitido? (true/false): ");
            boolean permitida = sc.nextBoolean();

            sc.nextLine();

            registros[i] =
                    new RegistroIP(ip, hora, permitida
                    );

            System.out.println();
        }

        System.out.println("===== RESULTADOS =====");

        for(int i = 0; i < registros.length; i++) {

            System.out.println(registros[i]);
        }
    }
}