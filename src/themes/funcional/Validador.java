package themes.funcional;

@FunctionalInterface
public interface Validador<T> {

    boolean validar(T t);

}
