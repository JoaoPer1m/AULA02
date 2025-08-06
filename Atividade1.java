 package Arraylist;

import java.util.ArrayList;
import java.util.Scanner;

public class Atividade1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numeros = new ArrayList<>();
        
        
        System.out.println("Digite números (0 para parar):");
        int numero = sc.nextInt();
        
        while (numero != 0) {
            numeros.add(numero);
            numero = sc.nextInt();
        }
        
     
        int soma = 0;
        for (int i = 0; i < numeros.size(); i++) {
            soma = soma + numeros.get(i);
        }
        
  
        System.out.println("A soma é: " + soma);
        
        sc.close();
    }
}