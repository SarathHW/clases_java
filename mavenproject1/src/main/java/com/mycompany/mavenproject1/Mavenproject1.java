package com.mycompany.mavenproject1;

import java.util.Scanner;

public class Mavenproject1 {

    public static void main(String[] args) {
//        System.out.println("Hello World!");
//        String nombre = new String("sarath");
//        System.out.println(nombre);
//        System.out.println("¿que edad tienes?");
//        Scanner input = new Scanner(System.in);
//        int edad;
//        edad = input.nextInt();
//        System.out.println("Tienes " + edad + "años");
          
//        for (int i = 0; i< nombre.length() ; i++) {
//            
//            System.out.println(i);
//        }
        
//        int numero = 10;
//                
//        while (numero >=5) {
//           numero--;
//           System.out.println(numero);
//        }    
//    
//        int x;
//        int y;
//        
//        System.out.println("valor de x e y");
//        
//        Scanner valor = new Scanner(System.in);
//        
//        x = valor.nextInt();
//        
//        y = valor.nextInt();  
//        
//        int z = y % x;
//        
//        System.out.println(z);
//                   
//        if (z == 0) {
//            System.out.println("Es multiplo");
//        } else {
//            System.out.println("No es multiplo");
//        }   
         
//        int x;
//        int y;
//        
//        Scanner multiplicacion = new Scanner(System.in);
//        
//        System.out.println("Introduce un numero");
//        
//        x = multiplicacion.nextInt();
//        
//        System.out.println("Introduce un numero");
//        
//        y = multiplicacion.nextInt();
//        
//        System.out.println(x * y);

// COVERTIDOS DE EUROS A PESETAS

//    int peseta = 166;
    
//    int euros;
//    
//    Scanner convertidor = new Scanner(System.in);
//    
//    System.out.println("Introduce el monto ");
//    
//    euros = convertidor.nextInt();
//    
//    System.out.println("Son " + euros * 166 + " pesetas");
    
// AREA DEL RECTANGULO

//    int base;
//    
//    int altura;
//    
//    System.out.println("Introduce la base ");
//    
//    Scanner scanner = new Scanner(System.in);
//    
//    base = scanner.nextInt();
//    
//    System.out.println("introduce la altura ");
//    
//    altura = scanner.nextInt();
//    
//    int area = base * altura;
//    
//    System.out.println("El area es " + area);

// VOLUMEN DE UN CONO

//    double volumen;
//    double radio;
//    double height;
//    
//    System.out.println("Introduce el radio ");
//    
//    Scanner scanner = new Scanner(System.in);
//    
//    radio = scanner.nextFloat();
//    
//    System.out.println("Introduce la altura ");
//    
//    height = scanner.nextFloat();
//    
//    volumen = Math.PI / 3 * Math.pow(radio, 2) * height;
//    
//    System.out.println(volumen);

// RELOJ


        int hora;

        System.out.println("Dime la hora");

        Scanner scanner = new Scanner(System.in);

        hora = scanner.nextInt();
        
        while (hora < 1 || hora > 24){
            System.out.println("Dime la hora idiota");
            hora = scanner.nextInt();       
        } 
        if (hora >= 6 && hora <= 12 ) {
            System.out.println("Buenos dias");
        } else if (hora >= 13 && hora <= 20) {
            System.out.println("Buenas tardes");                      
        } else if (hora >= 21 || hora <= 5) {
            System.out.println("Buenas noches");
        } 
    }   
}




  

