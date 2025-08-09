
import Clases.Personas;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Estudiantes
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
        //llamado al constructor sin argumentos
        Personas p = new Personas();
         
        //asignación y obtención de valores
        p.setCedula(987654321);
        System.out.println("El valor asignado actualmente a la cedula es:" + p.getCedula()); 
                
        //llamado al constructor con argumento 
       
        
    }
    
}
