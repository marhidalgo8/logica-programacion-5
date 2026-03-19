package com.diccionario;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    	Diccionario miDiccionario = new Diccionario();
        Scanner leer = new Scanner(System.in);
        
        int aciertos = 0;
        int errores = 0;

        List<String> seleccionadas = miDiccionario.obtener5Azar();

        System.out.println("--- ¡Bienvenido al examen de Inglés! ---");
        
        for (String palabraEsp : seleccionadas) {
            System.out.print("¿Cómo se escribe '" + palabraEsp + "' en inglés?: ");
            String respuesta = leer.nextLine().toLowerCase().trim();
            if (miDiccionario.comprobarTraduccion(palabraEsp, respuesta)) {
                System.out.println("✅ ¡Correcto!");
                aciertos++;
            } else {
                System.out.println("❌ Incorrecto.");
                errores++;
            }//if/else
            System.out.println();
        }//for

       
        System.out.println("--- Resultados Finales ---");
        System.out.println("Aciertos: " + aciertos);
        System.out.println("Errores: " + errores);
        
        leer.close();
    }//main method
    
}//clase main
