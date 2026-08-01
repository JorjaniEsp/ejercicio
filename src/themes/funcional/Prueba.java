package themes.funcional;

import java.util.function.Predicate;

public class Prueba {

    void main(){

//        Validador<String> prueba = ( str ) -> !str.isBlank();
//        System.out.println(prueba.validar(""));
//
//        Validador<Integer> validador = ( num ) -> num > 0;
//        System.out.println(validador.validar(1));

        Predicate<Integer> esPositivo = n -> n > 0;
        Predicate<Integer> esMultiplo3 = n -> n % 3 == 0;

        Predicate<Integer> validador = esPositivo.and(esMultiplo3.negate());

        System.out.println(validador.test(4));  // true (positivo y no múltiplo de 3)
        System.out.println(validador.test(9));  // false (positivo pero sí múltiplo de 3)
        System.out.println(validador.test(-4)); // false (no es positivo)


    }
}
