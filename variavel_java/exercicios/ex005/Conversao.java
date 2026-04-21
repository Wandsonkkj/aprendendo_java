package variavel_java.exercicios.ex005;

public class Conversao {

    public static void main(String[] args) {
        double valorEmDolar = 100;
        double valorConvertido = valorEmDolar * 4.94;

        System.out.println(String.format("Seu dinheiro em dólares é U$ %.2f, convertido em reais, fica apenas com R$ %.2f", valorEmDolar, valorConvertido));
    }
}