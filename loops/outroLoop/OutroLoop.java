package loops.outroLoop;
import java.util.Scanner;

public class OutroLoop {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        double mediaAvaliação = 0;
        double nota = 0;
        int totalNota = 0;

        while (nota != -1) {
            System.out.println("digite sua avaliação ou -1 para parar: ");
            nota = leitura.nextDouble();
    
            if (nota != -1) {
                mediaAvaliação += nota;
                totalNota++;
            }
        }

        if (totalNota == 0) {
            System.out.println("Sua avaliação tem média 0 ");
        }else{
            System.out.println(String.format("Sua média de avaliação é de %.1f", (mediaAvaliação / totalNota)));
        }
        

        leitura.close();
    }
}