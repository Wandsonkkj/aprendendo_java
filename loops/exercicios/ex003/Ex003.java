package loops.exercicios.ex003;
import java.util.Scanner;

public class Ex003 {
    public static void main(String[] args) {
        Scanner numero = new Scanner(System.in);

        System.out.println("digite um numero para saber seu fatorial");
        int num = numero.nextInt();

        int resultado = 1;

        for (int i = num; i > 0 ; i--) {
            resultado *= i;
        }

        System.out.println(String.format("O resultado de %d! é %d", num, resultado));

        numero.close();
    }
}
