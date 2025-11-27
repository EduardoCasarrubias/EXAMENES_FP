/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package pkg25550594_examen_eduardo;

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
       int val;
       boolean primo = true, noPrimo = false;

            
       System.out.println("introduce un valor: ");
        val = captu.nextInt();
        
        for(int i = 1; i <=val; i++){
            for(int e = 1; e <= i; e++){
                System.out.print(val);
                System.out.print("*");
            }
            System.out.println("");
        }
       
        

}
       }
