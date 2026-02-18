import java.util.HashMap;

public class Drawer {

    private final String drawerType;
    private MyList<Product> products;
    private HashMap<String, Integer> weightManagement;

    public Drawer(String drawerType, int drawerMaxWeight) {
        if (drawerType == null) {
            throw new NullPointerException("fachTyp");
        }
        if (drawerMaxWeight < 0) {
            throw new IllegalArgumentException("fachMaxGewicht");
        }
        this.drawerType = drawerType;
        this.products = new MyList<Product>();
        this.weightManagement = new HashMap<>();
        this.weightManagement.put("Maximales Fachgewicht", drawerMaxWeight);
        this.weightManagement.put("Aktuelles Fachgewicht", 0);
        this.weightManagement.put("Verfügbares Fachgewicht", drawerMaxWeight);
    }

    public String getDrawerType() {
        return drawerType;
    }

    public int getDrawerMaxWeight() {
        return weightManagement.get("Maximales Fachgewicht");
    }

    public int getDrawerCurrentWeight() {
        return weightManagement.get("Aktuelles Fachgewicht");
    }

    public int getDrawerCurrentSpace() {
        return weightManagement.get("Verfügbares Fachgewicht");
    }

    public MyList<Product> getProducts() {
        return products;
    }

    public Product getProductByName(String name) {
        MyNode<Product> result = products.getHead();
        while (result != null) {
            if (result.getData().getName().equals(name)) {
                Product foundedProduct = result.getData();
                return foundedProduct;
            }
            result = result.next;
        }
        return null;
    }



    public boolean isEnoughWeight(int weight, boolean isAdd) {
        return !isAdd || getDrawerCurrentSpace() >= weight;
    }

    public void adjustWeight(int weight, boolean isAdd) {
        int currWeight = getDrawerCurrentWeight();
        int currSpace = getDrawerCurrentSpace();
        int newCurrWeight = isAdd ? currWeight + weight : currWeight - weight;
        int newCurrSpace = isAdd ? currSpace - weight : currSpace + weight;
        this.weightManagement.put("Aktuelles Fachgewicht", newCurrWeight);
        this.weightManagement.put("Verfügbares Fachgewicht", newCurrSpace);
    }

    @Override
    public String toString() {
        String str = "";
        str += drawerType + ": ";
        MyNode<Product> current = products.getHead();
        while (current != null) {
            str += current.getData().toString();
            current = current.next;
            if (current != null) {
                str += ", ";
            }
        }
        return str;
    }

    public static void main(String[] args) {

    }
}
