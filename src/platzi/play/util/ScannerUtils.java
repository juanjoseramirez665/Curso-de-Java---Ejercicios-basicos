package platzi.play.util;

import platzi.play.contenido.Genero;

import java.util.Scanner;

public class ScannerUtils {
     public static final Scanner scanner = new Scanner(System.in);

     public static String capturarTexto(String mensaje) {
         System.out.println(mensaje + ": ");
         return scanner.nextLine();
     }


     public static int capturarNumero(String mensaje) {
         System.out.println(mensaje + ": ");


         while (!scanner.hasNextDouble()) {
             System.out.println("Dato no aceptado." + mensaje + ": ");
             scanner.next();
         }


         int dato = scanner.nextInt();
         scanner.nextLine();
         return dato;
     }


    public static double capturarDecimal(String mensaje) {
        System.out.println(mensaje + ": ");




        double dato = scanner.nextDouble();
        scanner.nextLine();
        return dato;

    }

    public static Genero capturarGenero(String mensaje) {
         while (true){

             System.out.println(mensaje + "Opciones: ");
             for (Genero genero : Genero.values()) {
                 System.out.println("-" + genero.name());
             }

             System.out.println("Cual quieres?");
             String entrada = scanner.nextLine();

             try{
                 return Genero.valueOf(entrada.toUpperCase());
             }catch(IllegalArgumentException e){
                 System.out.println("Genero no aceptado.");
             }
         }
    }



}
