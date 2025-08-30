package br.com.treino;

import java.util.Scanner;

public class Media {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Digite a primeira nota: ");
		double nota1 = sc.nextDouble();
		
		System.out.print("Digita a segunda nota: ");
		double nota2 = sc.nextDouble();
		
		double soma = nota1 + nota2;
		double media = soma / 2;
		
		System.out.println("Méida: " + media);
		
		sc.close();
	}

}
