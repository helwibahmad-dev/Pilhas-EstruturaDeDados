import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        iVerificador verificador = new Pilha();

        System.out.println("Digite uma palavra para verificar se é palindromo: ");
        String entrada = scanner.nextLine();

        if (verificador.verificar(entrada)){
            System.out.println("É palíndromo.");
        } else {
            System.out.println("Não é palindromo :( ");
        }

        scanner.close();
    }
}
