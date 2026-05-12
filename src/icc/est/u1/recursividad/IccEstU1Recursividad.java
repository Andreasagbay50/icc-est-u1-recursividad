/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package icc.est.u1.recursividad;

/**
 *
 * @author ASUS VIVOBOOK
 */
public class IccEstU1Recursividad {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Ejercicios ejercicios = new Ejercicios();
        System.out.println("Ejercicios 1");
        int rest1 = ejercicios.sumaConsecutivas(5);
        System.out.println(rest1);
       int resultadosdos= ejercicios.sumaConsecutivasPasos(5);
        System.out.println(resultadosdos);
        
        System.out.println("Ejercicio 2");
        int rest2 = ejercicios.getPotencia(2, 5);
        System.out.println(rest2);
        System.out.println("Ejercicio 3");
        int rest3 = ejercicios.sumaDigitos(456);
        System.out.println(rest3);
    }
    
   
    }
    

