package loops.exercicios.ex001;
import java.util.Scanner;

public class Ex001 {
    public static void main(String[] args) {
        Scanner numero = new Scanner(System.in);

        System.out.println("digite um número: ");
        int num = numero.nextInt();

        if (num > 0) {
            System.out.println("Seu numero é positivo");
        }else if(num < 0){
            System.out.println("número negativo");
        }else{
            System.out.println("seu numero é 0, não é nem um, nem outro");
        }

        numero.close();
    }
}
