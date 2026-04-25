package loops.adivinhar;

import java.util.Random;
import java.util.Scanner;

public class Adivinhar {
    public static void main(String[] args) {
        int aleatorio = new Random().nextInt(100);
        Scanner numero = new Scanner(System.in);

        int cont = 0;

        System.out.println("tente adivinhar o número em 5 tentativas: ");
        int tentativa = numero.nextInt();

        // for com condicional
        for (int i = 0; i < 4; i++) {

            if (tentativa != aleatorio) {

                if (aleatorio > tentativa) {
                    System.out.println("Mais, tente novamente. vc usou " +(cont + 1)+ " tentativa(s)");
                    tentativa = numero.nextInt();
                    cont++;

                } else if (aleatorio < tentativa) {
                    System.out.println("menos, tente novamente. vc usou " +(cont + 1)+ " tentativa(s)");
                    tentativa = numero.nextInt();
                    cont++;
                }

            } else {
                System.out.println("Parábens! vc acertou com " +(cont + 1)+ " tentativas");
                break;
            }
        }
        System.out.println("Mais sorte da próxima vez. O número era " + aleatorio);
        numero.close();
    }
}
