package themes.optional;

import javax.swing.text.html.Option;
import java.util.Optional;

public class Pract {
    void main(){
        Optional<Integer> num = Optional.of(42);
        System.out.println( num.isPresent() ?  num.get() : "vacio");

        // lo mismo pero con orElse()
        System.out.println( num.orElse(-1));

        Optional<String> str1 = Optional.empty();
        str1.ifPresent(System.out::println);

        Optional<String> str2 = Optional.of("Java");
        str1.ifPresent(System.out::println);

    }
}
