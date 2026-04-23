package condicionais.if_else;

public class Condicionais {
    public static void main(String[] args) {
        int idade = 18;
        
        if(idade <= 10){
            System.out.println("vc é uma criança");
        }else if(idade > 10 && idade < 18){
            System.out.println("vc é um adolecente");
        }else{
            System.out.println("vc é um adulto");
        }
    }    
}
