/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyecto.programacion;
import java.util.*;
/**
 *
 * @author JARET DOMINGUEZ
 */
public class ProyectoProgramacion {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int menu;
        boolean salir = false;
        do {
            System.out.println("CONECTA 4");
            System.out.println("");
            System.out.println("1) Modo Facil");
            System.out.println("2) Modo Dificil");
            System.out.println("0) Salir");
            System.out.println("Seleccione una opcion: ");
            menu = leer.nextInt();                  
            switch (menu) {
                case 1:
                    System.out.println("Modo Facil");
                    
                    
                    break;

                case 2:
                    System.out.println("Modo Dificil");
                    
                    break;

                case 0:
                    System.out.println("Juego cerrado");
                    salir = true;
                    break;

                default:
                    System.out.println("Opcion invalida");
            }
            System.out.println("");
            
        } while (!salir);
        leer.close();
    }

}
