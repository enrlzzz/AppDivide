package appdivide;

import java.util.Scanner;

public class AppDivide {

   
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Bem vindo ao AppDivide!");
        System.out.println("Digite dois numeros para serem divididos.");
        
        System.out.println("Digite o primeiro numero: ");
        int num1 = scanner.nextInt();
        
        System.out.println("Digite o segundo numero: ");
        int num2 = scanner.nextInt();
        
        int div = num1 / num2;
        
        System.out.println("A divisao dos dois numeros e: " +div);
    }
    
}
