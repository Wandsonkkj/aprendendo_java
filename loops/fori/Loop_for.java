package loops.fori;
import java.util.Scanner;

public class Loop_for {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in); 

        double mediaAvaliação = 0;
        double nota = 0;

        for (int i = 0; i < 3; i++) {
            System.out.println("digite sua avaliação: ");
            nota = leitura.nextDouble();
            mediaAvaliação += nota;
        }

        System.out.println(String.format("Sua média de avaliação é de %.1f", (mediaAvaliação/3) ));

        leitura.close();
    }
    

}
