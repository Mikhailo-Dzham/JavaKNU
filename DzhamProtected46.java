package dzham.access;

public class DzhamProtected46 {
    protected String message() {
        return "Захищений метод";
    }

    public static String inPackage(DzhamProtected46 object) {
        return object.message();
    }
}
