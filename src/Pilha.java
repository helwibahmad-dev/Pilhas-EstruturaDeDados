import java.util.Locale;
import java.util.Stack;

public class Pilha implements iVerificador{
    @Override
    public boolean verificar(String texto) {
        Stack<Character> pilha = new Stack<>();
        String textoLimpo = texto.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        System.out.println("\n===Empilhando=caracters===");
        for (char c : textoLimpo.toCharArray()) {
            pilha.push(c);
            System.out.println("Empilhado: " + c);
        }

        System.out.println("\n===Desempilhando e mostrando palavra invertida===");
        StringBuilder invertida = new StringBuilder();
        while (!pilha.isEmpty()){
            char c = pilha.pop();
            invertida.append(c);
            System.out.println("Desmpilhado: " + c + "|| Invertida: " + invertida);
        }
        System.out.println("\nPalavra escolhida: " + textoLimpo);
        System.out.println("Palavra invertida: " + invertida);
        return textoLimpo.equals(invertida.toString());
    }
}