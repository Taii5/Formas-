/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.formas;

import java.util.Scanner;

public class Principal {
  public static void main (String[]args){
      
    Scanner leia = new Scanner(System.in);
      
    Quadrado q = new Quadrado(5);
    System.out.println("Quadrado:");
    System.out.println("Área:" + q.CalcularArea());
    System.out.println("Perimetro:" + q.CalcularPerimetro());
    
    
    Retangulo r = new Retangulo(5, 3);
    System.out.println("Retângulo:");
    System.out.println("Área:" + r.CalcularArea());
    System.out.println("Perimetro:" + r.CalcularPerimetro());
  }   
}
