package themes.estructuras;

import java.util.*;

public class PractSet {
    public static Set<Integer> encontrarInterseccion(List<Integer> lista1, List<Integer> lista2) {
        Set<Integer> list1 = new  HashSet<>(lista1);
        Set<Integer> result = new  HashSet<>();
        for (Integer i : lista2) {
            if (list1.contains(i)) {
                result.add(i);
            }
        }
        return result;
    }
}
