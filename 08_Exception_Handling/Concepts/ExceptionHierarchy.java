// Topic - 2 : Exception Hierarchy
/*
 * EXCEPTION HIERARCHY
 * Throwable is the parent of Exception and Error.
 * RuntimeException is a subclass of Exception.
 */
public class ExceptionHierarchy {
    public static void main(String[] args) {
        System.out.println(Throwable.class.isAssignableFrom(Exception.class));
        System.out.println(Exception.class.isAssignableFrom(RuntimeException.class));
        System.out.println(Throwable.class.isAssignableFrom(Error.class));
    }
}
