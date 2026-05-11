package Ejercicio2.interfaz;

import Ejercicio2.negocio.SistemaSeguridad;

public class Main {

    public static void main(String[] args) {

        SistemaSeguridad[] sistemas = new SistemaSeguridad[3];

        sistemas[0] = new SistemaSeguridad("Banco", 4);
        sistemas[1] = new SistemaSeguridad("Correo", 1);
        sistemas[2] = new SistemaSeguridad("Universidad", 3);

        for(int i = 0; i < sistemas.length; i++) {

            System.out.println(sistemas[i]);
        }
    }
}