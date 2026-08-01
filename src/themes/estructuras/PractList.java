package themes.estructuras;

import java.util.*;

public class PractList {
    public static int encontrarMaximo(ArrayList<Integer> lista) {
        int mayor = lista.getFirst();
        int segundo = 0;
        for (int i = 1 ; i < lista.size(); i++) {
            if (lista.get(i) > mayor) {
                segundo = mayor;
                mayor =  lista.get(i);
            } else if(lista.get(i) > segundo) {
                segundo = lista.get(i);
            }
        }
        return segundo;
    }

    static void main() {
        ArrayList<Integer> lista = new ArrayList<>(List.of(3, 7, 2, 9, 4));
        System.out.println(encontrarMaximo(lista));

    }
}
