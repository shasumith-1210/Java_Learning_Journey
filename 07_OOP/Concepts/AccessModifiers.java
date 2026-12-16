// Topic - 18 : Access Modifiers

/*
 * ACCESS MODIFIERS
 *
 * Access modifiers control where classes and members can be accessed.
 * Java provides public, protected, package-private, and private access.
 */

class AccessExample {
    public String publicValue = "Public";
    protected String protectedValue = "Protected";
    String packageValue = "Package-private";
    private String privateValue = "Private";

    public String getPrivateValue() {
        return privateValue;
    }
}

public class AccessModifiers {
    public static void main(String[] args) {
        // Accessing Members from the Same Package
        AccessExample example = new AccessExample();
        System.out.println(example.publicValue);
        System.out.println(example.protectedValue);
        System.out.println(example.packageValue);
        System.out.println(example.getPrivateValue());
    }
}
