public class Product {

    private final String name;
    private final int weight;
    private final String drawerType;

    public Product(String name, int weight, String drawerType) {
        if (name == null || weight <= 0 || drawerType == null) {
            throw new NullPointerException();
        }
        this.name = name;
        this.weight = weight;
        this.drawerType = drawerType;
    }

    public String getName() {
        return name;
    }

    public int getWeight() {
        return weight;
    }

    public String getDrawerType() {
        return drawerType;
    }

    @Override
    public String toString() {
        String str = "";
        str += name + " (" + (float)weight/1000 + " Kg)";
        return str;
    }

    public static void main(String[] args) {

    }
}
