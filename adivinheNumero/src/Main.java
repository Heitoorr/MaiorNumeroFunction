import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean acertou = false;
        int numeroCorreto = 2;

        while(acertou == false){
            System.out.println("Digite um número de 1 a 5 para achar o número: ");
            int resposta = scanner.nextInt();
            if(resposta != numeroCorreto){
                acertou = false;
                System.out.println("Você errou, tente novamente");

            }else {
                acertou = true;
                System.out.println("Acertou!!!");
            }
        }
    }
}