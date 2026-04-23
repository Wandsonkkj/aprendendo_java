package condicionais.switch_case;

public class Switch {
    public static void main(String[] args) {
        int numero = 15;

        int parImpar = numero % 2;

        switch (parImpar) {
            case 1:
                System.out.println("O número é ímpar");
                break;
            case 0:
                System.out.println("o numero é par");
                break;
            default:
                break;
        }
    }
}
