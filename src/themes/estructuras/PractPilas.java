package themes.estructuras;

import java.util.ArrayDeque;
import java.util.Deque;

public class PractPilas {

    public static Integer verTope(Deque<Integer> pila) {
        return pila.peek();
    }


    // ( )
    public static boolean esBalanceado(String expresion) {
        Deque<Character> pila = new ArrayDeque<>();
        for(char c : expresion.toCharArray()) {
            if(c == '(') {
                pila.push(c);
            } else if(c == ')' &&  pila.isEmpty()) {
                return false;
            } else if(c == ')' && !pila.isEmpty()) {
                pila.pop();
            }
        }
        return true;
    }

    public static boolean esBalanceado2(String expresion) {
        Deque<Character> pila = new ArrayDeque<>();
        for(char c : expresion.toCharArray()) {
            if(c == '(' || c == '[' || c == '{'  ) {
                pila.push(c);
            } else if( (c == ')' || c == ']' || c == '}' ) &&  pila.isEmpty()) {
                return false;
            } else if(c == ')' || c == ']' || c == '}') {
                char cc = pila.pop();
                if (c == ')' && cc != '(') return false;
                if (c == ']' && cc != '[') return false;
                if (c == '}' && cc != '{') return false;
            }
        }
        return pila.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println(esBalanceado2("({[}})"));
    }
}
