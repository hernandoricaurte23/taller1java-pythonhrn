
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author herna
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
     

        Scanner lector = new Scanner(System.in);

        System.out.println("Ingrese el nombre: ");
        String nombre = lector.nextLine();

        System.out.println("Ingrese el apellido: ");
        String apellido = lector.nextLine();

        System.out.println("Ingrese la edad: ");
        int edad = lector.nextInt();

        System.out.println("Ingrese el sexo (Masculino/Femenino): ");
        String sexo = lector.next();

        if (edad >= 18) {
            System.out.println("Es mayor de edad.");
        } else {
            System.out.println("Es menor de edad.");
        }
        
        if (sexo.equals("Masculino")) {
            System.out.println("Es un Hombre.");
        } else {
            System.out.println("Es una Mujer.");
        }
    }
}
    

