package br.com.treino;

import java.util.Scanner;

public class Soma {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Digite um número: ");
		int n1 = sc.nextInt();
		
		System.out.print("Digite outro número: ");
		int n2 = sc.nextInt();
		
		int resultado = n1 + n2;
		
		System.out.println("A soma dos números " + n1 + " + " + n2 + " é " + resultado);
		
		sc.close();
	}

}
