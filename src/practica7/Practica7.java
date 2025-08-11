
package practica7;

import java.util.ArrayList;
import java.util.Scanner;

public class Practica7 {

    public static void main(String[] args) {
        
        // Declarar el ArrayList para almacenar nombres
        ArrayList<String> nombres = new ArrayList<>();
        
        // Crear el objeto Scanner para leer entrada por teclado
        Scanner sc = new Scanner(System.in);
        
        // Pedir exactamente 3 nombres
        for (int i = 1; i <= 3; i++) {
            System.out.print("Ingrese el nombre " + i + ": ");
            String nombre = sc.nextLine();
            nombres.add(nombre); // Almacenar el nombre en el ArrayList
        }
        
        // Mostrar todos los nombres ingresados
        System.out.println("\nLista de nombres ingresados:");
        for (String nombre : nombres) {
            System.out.println(nombre);
        }
        
        sc.close();
    }
}
