package GeradorTabuada;

import java.util.Scanner;

public class GeradorDeTabuada {
    static void main(String[] args) {
        var scanner = new Scanner(System.in);

        System.out.print("Digite um número para gerar a tabuada: ");
        int number = scanner.nextInt();


        if(number <= 0) {
            System.out.println("Número inválido! Digite um número positivo.");
        } else {
            System.out.println("Tabuada de " + number);
            for (int n = 1; n <= 10; n++) {
                var result = number * n;
                System.out.println(number + " x " + n + " = " + result);
            }
        }
    }
}