package loops.exercicios.ex002;

import java.util.Scanner;

public class Ex002 {
    public static void main(String[] args) {
        Scanner num1 = new Scanner(System.in);
        
        System.out.println("digite um número: ");
        int n1 = num1.nextInt();
        System.out.println("digite mais um número: ");
        int n2 = num1.nextInt();

        if (n1 > n2 || n2 > n1) {
            if (n1 > n2) {
                System.out.println(n1);
            }else{
                System.out.println(n2);
            }
        }else{
            System.out.println("são número iguais");
        }
        num1.close();
        
    }
}
