package br.com.treino;

import java.util.Scanner;

public class AnoNascimento {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ano de nascimento: ");
        int anoNascimento = sc.nextInt();

        int anoAtual = java.time.LocalDate.now().getYear();
        int idade = anoAtual - anoNascimento;

        System.out.println("Sua idade é " + idade);

        sc.close();
    }
}
