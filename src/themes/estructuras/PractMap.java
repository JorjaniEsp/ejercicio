package themes.estructuras;

import java.util.HashMap;
import java.util.Map;

public class PractMap {

    public static Map<String, Integer> contadorPalabras(String palabra) {
        if (palabra == null || palabra.isEmpty()) {return new HashMap<String,Integer>();}
        String[] palabras = palabra.split(" ");
        Map<String, Integer> pl = new HashMap<>();
        for(int i = 0; i < palabras.length; i++){
            if(!pl.containsKey(palabras[i])){
                pl.put(palabras[i], 1);
                continue;
            }
            pl.put(palabras[i],pl.get(palabras[i]) + 1);
        }
        return pl;
    }

    public static Character primerNoRepetido(String texto) {
        Map<Character, Integer> caracteres = new HashMap<>();
        for(char c : texto.toCharArray()){
            if(!caracteres.containsKey(c)){
                caracteres.put(c, 1);
            } else {
                caracteres.put(c, caracteres.get(c)+1);
            }
        }

        for(char c : texto.toCharArray()){
            if(caracteres.containsKey(c) && caracteres.get(c) == 1) {
                return c;
            }
        }

        return null;
    }

    public static void main(String[] args) {
        System.out.println(primerNoRepetido("programacion"));
    }
}
