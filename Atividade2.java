package Arraylist;

import java.util.ArrayList;
import java.util.Scanner;

public class Atividade2 {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        ArrayList<Integer> numeros = new ArrayList<>();
	        
	     
	        System.out.println("Digite números (0 para parar):");
	        int numero = sc.nextInt();
	        
	        while (numero != 0) {
	            numeros.add(numero);
	            numero = sc.nextInt();
	        }
	        
	      
	        System.out.println("Números pares:");
	        for (int i = 0; i < numeros.size(); i++) {
	            int n = numeros.get(i);
	            if (n % 2 == 0) {
	                System.out.println(n);
	            }
	        }
	        
	        sc.close();
	    }
	}

