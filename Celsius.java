package br.com.treino;

import java.util.Scanner;

public class Celsius {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Digite a temperatura em Celsius: ");
		double C = sc.nextInt();
		
		double F = (C * 9/5) + 32;
		
		System.out.println("Em Fahrenheit: " + F);
		
		sc.close();
	}

}
