package themes.streams;

import java.util.*;
import java.util.stream.Collectors;

public class Pract {
    void main() {
        List.of(1,2,3,4,5,6,7,8,9,20).stream()
                .filter(x -> x > 3)
                .toList()
                .forEach(System.out::println);


        List.of("perro", "gato", "elefante", "oso")
                .stream()
                .filter( str -> str.length() > 3)
                .map(String::toUpperCase)
                .forEach(System.out::print);

        List.of(8, 3, 15, 1, 9, 4, 20, 2)
                .stream()
                .sorted()
                .limit(3)
                .forEach(System.out::println);

        List.of(8, 3, 15, 1, 9, 4, 20, 2)
                .stream()
                .sorted(Comparator.reverseOrder())
                .limit(3)
                .forEach(System.out::println);

        List.of(2, 4, 6, 8)
                .stream()
                .reduce(1, (total, num) -> total * num );

        List.of("java", "python", "go", "kotlin").stream()
                .filter( str -> str.length() > 2)
                .collect(Collectors.joining(", "));

        List.of(5, 3, 5, 1, 3, 2, 1, 4).stream()
                .distinct()
                .sorted()
                .forEach(System.out::println);

        List.of(12, 7, 33, 4, 19, 2, 25, 8)
                .stream()
                .filter(x -> x % 2 == 0)
                .forEach(System.out::println);

        List.of("kotlin", "java", "go", "rust", "c")
                .stream()
                .map( str -> str.length())
                .forEach(System.out::println);

        int m = List.of(4, 8, 15, 16, 23, 42)
                .stream()
                .reduce(0, (total, num) -> total + num);
        System.out.println("n = " + m);

        // aqui no se puede solucionar metiendolos en un treeSet?
        List.of("perro", "gato", "perro", "loro", "gato", "pez")
                .stream()
                .sorted()
                .distinct()
                .forEach(System.out::println);

        List.of(3, 12, 7, 18, 5, 21, 9, 14)
                .stream()
                .filter(x -> x > 10)
                .sorted(Comparator.reverseOrder())
                .limit(2)
                .forEach(System.out::println);

        List.of("ana", "luis", "carla", "bob", "maria", "tom")
                .stream()
                .filter(str -> str.length() > 3)
                .map(String::toUpperCase)
                .collect(Collectors.joining(" - "));

        long nombres = List.of(List.of("Ana", "Luis"), List.of("Carla"), List.of("Bob", "Tom", "Sara"))
                .stream()
                .flatMap(lista -> lista.stream())
                .count();

        // primero
        Optional<Integer> primero = List.of(4, 9, 15, 22, 7, 30)
                .stream()
                .filter( n -> n > 20)
                .findFirst();
        System.out.println("primero = " + (primero.orElse(-1)));

        //almenos uno con z?
        boolean unoInicarConZ = List.of("ana", "beto", "caro", "dani")
                .stream()
                .anyMatch( str -> str.charAt(0) == 'z');
        System.out.println("¿alguno empieza con z? = " + unoInicarConZ);

        // todos multiplos de 10
        boolean sonMultiplos10 = List.of(10, 20, 30, 40)
                .stream()
                .allMatch( n -> n % 10 == 0);

        System.out.println("¿Son multiplos de 10? = " + sonMultiplos10);

        // formato correcto de correos?
        boolean algunoConFormatoCorrecto = List.of("ana@gmail.com", "beto@yahoo.com", "caro@gmail.com")
                .stream()
                .anyMatch( str -> str.endsWith("@gmail.com"));

        System.out.println("Termina uno con @gmail.com = " + algunoConFormatoCorrecto);

        // el impar más chico
        Optional<Integer> imparChico = List.of(5, 12, 8, 21, 3, 17, 9)
                .stream()
                .filter(n -> n % 2 != 0)
                .sorted()
                .findFirst();
        System.out.println("Impar mas chico = " + imparChico.orElse(-1));

        // frutas de 4 letras.
        String frutas = List.of("manzana", "pera", "uva", "sandía", "kiwi", "mango")
                .stream()
                .filter( str -> str.length() > 4)
                .map(String::toUpperCase)
                .sorted()
                .collect(Collectors.joining(" | "));

        System.out.println("Frustas de 4 letras en la lista = " + frutas);
    }
}
