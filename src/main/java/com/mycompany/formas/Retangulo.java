/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.formas;

public class Retangulo extends Quadrilatero {
    public Retangulo (double comp, double larg){
        super (comp, larg, comp, larg);
    }
    
    @Override
    public double CalcularArea(){
        return lado1 * lado2;
    }
}