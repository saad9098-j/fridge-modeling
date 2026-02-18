import java.util.HashMap;
import java.util.Objects;

public class Fridge {

    private MyList<Drawer> drawers;
    private HashMap<String, Integer> weightManagement;

    public Fridge(int maxWeight) {
        if (maxWeight <= 0) {
            throw new IllegalArgumentException("Das maximale Gewicht muss positiv sein");
        }
        this.drawers = new MyList<Drawer>();
        String[] drawerNames = {"Molkerei", "Fleisch", "Fisch", "Eisfach"};
        for (String drawerName : drawerNames) {
            Drawer newDrawer = new Drawer(drawerName, 10000);
            MyNode<Drawer> newDrawerNode = new MyNode<>(newDrawer);
            drawers.addLast(newDrawerNode);
        }
        this.weightManagement = new HashMap<>();
        this.weightManagement.put("Maximales Gewicht", maxWeight);
        this.weightManagement.put("Aktuelles Gewicht", 0);
        this.weightManagement.put("Verfügbares Gewicht", maxWeight);
    }

    public Fridge(int maxWeight, int[] drawerWeights) {
        if (maxWeight <= 0) {
            throw new IllegalArgumentException("Das maximale Gewicht muss positiv sein");
        }
        this.drawers = new MyList<Drawer>();
        String[] drawerNames = {"Molkerei", "Fleisch", "Fisch", "Eisfach"};
        int i = 0;
        for (String drawerName : drawerNames) {
            Drawer newDrawer = new Drawer(drawerName, drawerWeights[i]);
            MyNode<Drawer> newDrawerNode = new MyNode<>(newDrawer);
            drawers.addLast(newDrawerNode);
            i++;
        }
        this.weightManagement = new HashMap<>();
        this.weightManagement.put("Maximales Gewicht", maxWeight);
        this.weightManagement.put("Aktuelles Gewicht", 0);
        this.weightManagement.put("Verfügbares Gewicht", maxWeight);
    }

    public MyList<Drawer> getDrawers() {
        return drawers;
    }

    public int getMaxWeight() {
        return weightManagement.get("Maximales Gewicht");
    }

    public int getCurrentWeight() {
        return weightManagement.get("Aktuelles Gewicht");
    }

    public int getCurrentSpace() {
        return weightManagement.get("Maximales Gewicht");
    }

    public Drawer getDrawerByType(String type) {
        MyNode<Drawer> result = this.drawers.getHead();
        while (!result.getData().getDrawerType().equals(type)) {
            result = result.next;
        }
        return result.getData();
    }

    public Drawer getProductDrawer(String name) {
        MyNode<Drawer> curr = this.drawers.getHead();
        while (curr.getData().getProductByName(name) == null) {
            curr = curr.next;
            if (curr == null) {
                return null;
            }
        }
        return curr.getData();
    }

    public boolean isEnoughWeight(int weight, boolean isAdd) {
        return !isAdd || getCurrentSpace() >= weight;
    }

    public void adjustWeight(int weight, boolean isAdd) {
        int currWeight = getCurrentWeight();
        int currSpace = getCurrentSpace();
        int newCurrWeight = isAdd ? currWeight + weight : currWeight - weight;
        int newCurrSpace = isAdd ? currSpace - weight : currSpace + weight;
        this.weightManagement.put("Aktuelles Fachgewicht", newCurrWeight);
        this.weightManagement.put("Verfügbares Fachgewicht", newCurrSpace);
    }

    public void addProduct(String productName, int productWeight, String productDrawer) {
        Drawer drawer = getDrawerByType(productDrawer);
        boolean isEnough = isEnoughWeight(productWeight, true);
        boolean isEnoughInDrawer = drawer.isEnoughWeight(productWeight, true);
        if (!isEnough || !isEnoughInDrawer) {
            System.out.println("Diese Kapazität ist nicht vorahnden\n");
            throw new IllegalArgumentException("Produkt konnte nicht hineingelegt werden");
        }
        Product newProduct = new Product(productName, productWeight, productDrawer);
        MyNode<Product> newProductNode = new MyNode<>(newProduct);
        if (!Objects.equals(productDrawer, "Eisfach")) {
            drawer.getProducts().addLast(newProductNode);
        } else {
            drawer.getProducts().addFirst(newProductNode);
        }
        adjustWeight(productWeight, true);
        drawer.adjustWeight(productWeight, true);
    }

    public Product removeProduct(String productName) {
        Drawer drawer = getProductDrawer(productName);
        if (drawer == null) {
            System.out.println("Produkt nicht gefunden");
            return null;
        }

        MyList<Product> products = drawer.getProducts();
        Product removedProduct = null;
        int removedWeight = 0;

        if (drawer.getDrawerType().equals("Eisfach")) {
            MyList<Product> temp = new MyList<>();

            // pop until target is on top (head)
            while (products.getHead() != null &&
                    !products.getHead().getData().getName().equals(productName)) {
                temp.addFirst(products.removeFirst()); // move node
            }

            // now either head is target or not found
            if (products.getHead() == null) {
                // restore and return null
                while (temp.getHead() != null) {
                    products.addFirst(temp.removeFirst());
                }
                System.out.println("Produkt nicht gefunden");
                return null;
            }

            // remove target (pop)
            MyNode<Product> removedNode = products.removeFirst();
            removedProduct = removedNode.getData();
            removedWeight = removedProduct.getWeight();

            // restore
            while (temp.getHead() != null) {
                products.addFirst(temp.removeFirst());
            }

        } else {
            // normal drawers: remove first matching
            MyNode<Product> prev = null;
            MyNode<Product> curr = products.getHead();

            while (curr != null) {
                if (productName.equals(curr.getData().getName())) {
                    removedProduct = curr.getData();
                    removedWeight = removedProduct.getWeight();

                    if (prev == null) products.setHead(curr.next);
                    else prev.next = curr.next;

                    curr.next = null; // optional detach
                    break;            // remove only one
                }
                prev = curr;
                curr = curr.next;
            }

            if (removedProduct == null) {
                System.out.println("Produkt nicht gefunden");
                return null;
            }
        }

        adjustWeight(removedWeight, false);
        drawer.adjustWeight(removedWeight, false);
        return removedProduct;
    }

    @Override
    public String toString() {
        String str = "";
        str += "Dieser Kühlschrank hat 4 Fächer:\n";
        MyNode<Drawer> current = this.drawers.getHead();
        while (current != null) {
            str += current.getData().toString();
            str += "\n";
            current = current.next;
        }
        return str;
    }

    public static void main(String[] args) {

    }
}
