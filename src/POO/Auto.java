/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package POO;

/**
 *
 * @author LABO B 10
 */
public class Auto {
    String Marca;
    String Modelo;
    double Velocidad = 100;
    
    
    public Auto (String Marca, String Modelo, double Velocdad){
        this.Marca = Marca;
        this.Modelo= Modelo;
        this.Velocidad= Velocidad;
        }
void acelerar (){
    if (Velocidad > 0){
        System.out.println("La velocidad actual a aumentado es de "+ Velocidad +"km");
}
}
void frenar (){ 
        if (Velocidad < 0){
            System.out.println("La velocidad a disminuido es de "+ Velocidad+ "km");
    }
}
}
    

    



