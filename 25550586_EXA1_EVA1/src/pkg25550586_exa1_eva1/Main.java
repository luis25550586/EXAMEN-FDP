/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package pkg25550586_exa1_eva1;

import java.util.Scanner;

/**
 *
 * @author invitado
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner captu = new Scanner (System.in);
        int nata, cicli, carre, total;
        System.out.println("Tiempo en natacion: ");
        nata = captu.nextInt();
        
        System.out.println("Tiempo en ciclismo: ");
        cicli = captu.nextInt();
        
        System.out.println("Tiempo en carrera: ");
        carre = captu.nextInt();
        
        total = nata + cicli + carre;
        
        if ((total < 120 ) && (total > 60) ){
            
            System.out.println("Calificacion exelente");}
            else if ((total < 150 ) && (cicli > 70)){
            System.out.println("Calificacion Buena");}        
            else {
            System.out.println("Calificacion Regular");}         
    
        
    }
    
}
