package br.com.treino;

import java.util.Scanner;	

public class variaveis {
	public static void main(String[] args) {
		try (Scanner sc = new Scanner(System.in)) {
			System.out.print("Digite sua idade: ");
			int idade = sc.nextInt();
			
			System.out.println("Sua idade é " + idade);
		}
	}
}
