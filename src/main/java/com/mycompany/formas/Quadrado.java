/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.formas;

public class Quadrado extends Quadrilatero {
    public Quadrado(double lado){
        super (lado, lado, lado, lado);
    }
    
    @Override
    public double CalcularArea(){
        return lado1 * lado1;
    }
}
