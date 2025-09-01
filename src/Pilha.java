import java.util.Stack;

public class Pilha implements iVerificador{
    @Override
    public boolean verificar(String texto) {
        Stack<Character> pilha = new Stack<>();
        String textoLimpo = texto.replaceAll("[^a-zA-Z0-9]", "");

        for (char c: textoLimpo.toCharArray()){
            pilha.push(c);
        }
        for (char c : textoLimpo.toCharArray()){
            if (c != pilha.pop()){
                return false;
            }
        }
        return true;
    }
}
