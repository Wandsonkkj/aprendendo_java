package condicionais.leitura_dados;
import java.util.Scanner;

public class Leitura {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.println("Enter your favore movie: ");
        String filme = leitura.nextLine();

        System.out.println("Enter the year of lancament: ");
        int anoLancamento = leitura.nextInt();

        System.out.println("entrer your avaliation: ");
        double avaliation = leitura.nextDouble();

        System.out.println(String.format("Seu filme é %s e o ano de lançamento é %d. avaliação: %.1f", filme, anoLancamento, avaliation));
        leitura.close();

        
    }
    
}