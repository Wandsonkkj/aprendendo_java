package variavel_java.exercicios.ex001;

public class Temperatura {
    public static void main(String[] args) {
        double temperatura = 100.53;

        double conversao = (temperatura * 1.83) + 32;

        System.out.println(String.format("sua temepratura é " + temperatura + "com a conversão fica " + conversao));
    }

}
