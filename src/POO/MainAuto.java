/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package POO;

import java.util.Scanner;

/**
 *
 * @author LABO B 10
 */
public class MainAuto {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        
        
        Auto a1 = new Auto ("Ford","Mustang GT Perfomance",250);
       
        
        
        a1.acelerar();
        a1.frenar();
        
    }
    
}
