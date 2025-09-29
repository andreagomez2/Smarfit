package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Membresia SmarFit🏋");

        //Objetivo:crear un sofware que permita
        //el ingreso de un usuario con nombre y contraseña
        //que solo permita hasta 3 intentos
        //y si no lo logra ingresar correctamente lo bloquee
        //1. simulando los datos de BD
        String nombreGuardadoBD="andreag1701";
        String contraseñaGuardadaBD="andre1701";

        //2. capturando los datos del usuarios:


        //3. comparar si los datos coinciden o NO

        //4. contador de opciones(intentos)
        Integer contador=0;
        while (contador<3){
            Scanner leerTeclado= new Scanner(System.in);
            System.out.println("1.digita tu usuario:👩🏼");
            String nombreDigitado=leerTeclado.nextLine();
            System.out.println("2. digita tu contraseña:🤪");
            String contraseñaDigitada=leerTeclado.nextLine();
            if(nombreGuardadoBD.equals(nombreDigitado)&&contraseñaGuardadaBD.equals(contraseñaDigitada)) {
                System.out.println("Bienvenido");
                break;

            }else{

                System.out.println("corazon no podes entrar");
                contador++;
            }
        }
    }
}