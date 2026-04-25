package projeto_final;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner informacao = new Scanner(System.in);

        System.out.println("Digite seu nome: ");
        String nome = informacao.nextLine();

        System.out.println("-------------------------");

        System.out.println("Qual tipo de conta vc prefere ter: ");
        String conta = "";

        int cont = 0;
        while (cont == 0) {
            System.out.println("""
                1 - conta corrente
                2 - conta poupança
                    """);
                int opcao = informacao.nextInt();

                if (opcao == 1) {
                    conta = "Conta corrente";
                    cont ++;
                }else if(opcao == 2){
                    conta = "Conta poupança";
                    cont ++;
                }else {
                    System.out.println("Opção inválida");
                }
        }

        System.out.println("-------------------------");

        System.out.println("deposite um valor inicial: ");
        double valor = informacao.nextDouble();

        System.out.println("-------------------------");

        System.out.println(String.format("""
        *************************

        Nome:              %s
        Tipo Conta:        %s
        Saldo Inicial:     %.2f
    
        *************************
            """, nome, conta, valor));
        

        int contador = 0;
        while (contador == 0) {
            System.out.println("-------------------------");
            System.out.println("""
                Operações

                1- Consultar saldo
                2- Receber valor 
                3- Transferir valor
                4- Sair
                    """);
            System.out.println("-------------------------");
            System.out.println("Digite o número da sua opção: ");
            int escolha = informacao.nextInt();

            System.out.println("-------------------------");

            switch (escolha) {
                case 1:
                    System.out.println(String.format("seu saldo é de R$%.2f", valor));
                    System.out.println("-------------------------");
                    break;

                case 2:
                    System.out.println("quanto você pretende depositar?: ");
                    double deposito = informacao.nextDouble();

                    valor += deposito;
                    System.out.println("seu depósito foi bem sucedido.");
                    System.out.println("-------------------------");
                    break;

                case 3:
                    System.out.println("quanto vc pretende tranferir?: ");
                    double tranferencia = informacao.nextDouble();

                    valor -= tranferencia;
                    System.out.println("Sua tranferência foi bem sucedida");
                    System.out.println("-------------------------");
                    break;

                case 4:
                    contador++;
                    System.out.println("Obrigado por usar nosso sistema!");
                    System.out.println("-------------------------");
                    break;
            }

        }
        
                
        informacao.close();
    }
}
