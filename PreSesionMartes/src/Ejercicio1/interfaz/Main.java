package Ejercicio1.interfaz;

import Ejercicio1.negocio.Usuario;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int MAX = 5;
        Usuario listaUsuarios[] = new Usuario[MAX];
        for (int i=0; i<listaUsuarios.length; i++ ){
            listaUsuarios[i]=new Usuario();
            System.out.println("---Usuario "+ (i+1) +"---");
            System.out.println("Ingrese su nombre");
            listaUsuarios[i].setNombreUsuario(sc.nextLine());
            System.out.println("Ingrese su correo");
            listaUsuarios[i].setMail(sc.nextLine());
            while(!listaUsuarios[i].getMail().contains("@")) {
                System.out.println("Correo invalido. Intente de nuevo");
                System.out.println("Ingrese su correo");
                listaUsuarios[i].setMail(sc.nextLine());
            }
            System.out.println("Ingrese su contraseña");
            listaUsuarios[i].setPassword(sc.nextLine());
            while(listaUsuarios[i].getPassword()==null){
                System.out.println("Ingrese su contraseña");
                listaUsuarios[i].setPassword(sc.nextLine());
            }

        }
        for (int j=0; j<listaUsuarios.length; j++){
            System.out.println("Usuario "+ (j+1)+ "\n");
            System.out.println(listaUsuarios[j].toString());
        }


    }
}