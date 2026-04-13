/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LibJoptionpane;

import javax.swing.JOptionPane;

/**
 *
 * @author Alumno
 */
public class AutoMain {
    public static void main(String[] args) {
        
        String marca = JOptionPane.showInputDialog("Ingresa tu marca");
        String modelo = JOptionPane.showInputDialog("Ingresa tu modelo");
        AutoJava auto1 = new AutoJava ("Ferrari","Purosangue:");
        
        auto1.arrancar();
        
    }
    
}
