package variavel_java.exercicios.ex004;

public class Desconto {

    public static void main(String[] args) {
        
        double precoOriginal = 30.67;
        double percentualDesconto = 8;

        double novoPreco = precoOriginal - (precoOriginal * (percentualDesconto/100));

        System.out.println(String.format("Promoção!! de R$ %.2f caiu para R$ %.2f apenas hoje", precoOriginal, novoPreco));

    }
}