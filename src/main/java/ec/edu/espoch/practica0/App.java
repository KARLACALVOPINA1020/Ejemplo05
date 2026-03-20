/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.espoch.practica0;

import java.util.Scanner;
public class App {

    public static void main(String[] args) {
         Scanner Leer = new Scanner (System.in);
         int [] temperaturas = new int [7];
         int suma= 0;
         int mayor=0;
         int contador =0;
         double promedio = suma / 7.0;
         int posicion=1;
         //ingrese los datos 
         for (int i= 0; i< 7; i++){
             System.out.println("temperaturas dia: " + (i+1) );
             temperaturas [i] = Leer.nextInt();
             suma += temperaturas [i];
         }
        //Mostrar datos
        for (int i= 0; i< 7; i++){
            System.out.println("dia: " + (i+1) + temperaturas [i]);
        }
        //promedio 
        System.out.println("total : " + suma);
        System.out.println("promedio : " + promedio);
        //mayor 
        mayor= temperaturas[0];
          for (int i =1; i<7; i++){
            if (temperaturas[i]> mayor){
             contador++;
        }
    }
     System.out.println("mayores al promedio: " + contador);
    
    //buscar
    System.out.print("Ingrese temperatura a buscar: ");
        int b = Leer.nextInt();

        int n=0;
        for (int i = 0; i < 7; i++) {
            if (temperaturas[i] == b) {
                contador++;
            }
        }

        if (contador >0){
            System.out.println("Si existe");
        }
       else
            System.out.println("No existe");

        Leer.close();
}
}


