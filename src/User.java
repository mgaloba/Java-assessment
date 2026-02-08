// access modifier-ების მაგალითი
public class User {

    public String publicField = "Public ველი";
    String defaultField = "Default ველი";
    private String privateField = "Private ველი";

    // setter private ველისთვის
    public void setPrivateField(String value) {
        this.privateField = value;
    }

    // getter private ველისთვის
    public String getPrivateField() {
        return privateField;
    }

    public static void main(String[] args) {
        User user = new User();

        System.out.println(user.publicField);
        System.out.println(user.defaultField);

        user.setPrivateField("შეცვლილი private მნიშვნელობა");
        System.out.println(user.getPrivateField());
    }
}

