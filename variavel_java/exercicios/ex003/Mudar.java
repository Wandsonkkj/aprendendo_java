package variavel_java.exercicios.ex003;

public class Mudar {
    public static void main(String[] args) {
        double numero = 5.60;

        int inteiro = (int) numero;

        System.out.println(String.format("Seu numero foi convertido de %f para %d ", numero, inteiro));
    }
}
