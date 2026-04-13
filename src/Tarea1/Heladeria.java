/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tarea1;

import java.util.Scanner;

/**
 *
 * @author Alumno
 */
public class Heladeria {
    public static void main(String[] args) {
        
        Scanner input = new Scanner (System.in);
        
        String Sabor ;
        
        System.out.println("ingrese el sabor que desea");
        Sabor = input.next();
        
        if (Sabor.equals("chocolate")||Sabor.equals("vainilla")||Sabor.equals("frutilla")||Sabor.equals("dulce de leche")){
            
            System.out.println("Si, hay "+ Sabor);
        }
        else{
            System.out.println("No hay "+ Sabor);
        }
               
        
    }

    
}
