public class Main {
    public static void main(String[] args) {

        // 1) Kühlschrank erstellen (Gesamtgewicht in Gramm)
        Fridge myFridge = new Fridge(40000); // 40 kg

        System.out.println("=== Startzustand ===");
        System.out.println(myFridge);

        // 2) Produkte hinzufügen (wie in Aufgabe)
        System.out.println("\n=== Produkte hinzufügen ===");
        safeAdd(myFridge, "Wurst", 2000, "Fleisch");
        safeAdd(myFridge, "Käse", 1500, "Molkerei");
        safeAdd(myFridge, "Forelle", 5000, "Fisch");

        // Eisfach: wir legen mehrere rein (Stack-Logik: addFirst)
        safeAdd(myFridge, "Bananeneis", 1200, "Eisfach");
        safeAdd(myFridge, "Schokoeis", 1100, "Eisfach");
        safeAdd(myFridge, "Pizza", 900, "Eisfach");

        System.out.println("\n=== Inhalt nach dem Einlegen ===");
        System.out.println(myFridge);

        // 3) Entfernen aus normalem Fach (beliebig)
        System.out.println("\n=== Entferne 'Käse' (Molkerei) ===");
        Product removed1 = myFridge.removeProduct("Käse");
        System.out.println("Entfernt: " + removed1);
        System.out.println(myFridge);

        // 4) Entfernen aus Eisfach (soll temporär alles darüber ausräumen und wieder reinlegen)
        // Wenn Eisfach top = zuletzt eingelegt (bei dir: addFirst => head ist top)
        System.out.println("\n=== Entferne 'Bananeneis' (Eisfach, Stack-Regel) ===");
        Product removed2 = myFridge.removeProduct("Bananeneis");
        System.out.println("Entfernt: " + removed2);
        System.out.println(myFridge);

        // 5) Entferne oberstes Eisfach-Produkt (soll direkt gehen)
        System.out.println("\n=== Entferne 'Pizza' (Eisfach Top) ===");
        Product removed3 = myFridge.removeProduct("Pizza");
        System.out.println("Entfernt: " + removed3);
        System.out.println(myFridge);

        // 6) Test: nicht vorhandenes Produkt
        System.out.println("\n=== Entferne 'NichtDa' ===");
        Product removed4 = myFridge.removeProduct("NichtDa");
        System.out.println("Entfernt: " + removed4);
        System.out.println(myFridge);

        // 7) Test: Gewichtslimit sprengen
        System.out.println("\n=== Test Gewichtslimit (soll fehlschlagen) ===");
        safeAdd(myFridge, "Riesen-Produkt", 100000, "Fisch"); // 100kg

        System.out.println("\n=== Ende ===");
        System.out.println(myFridge);
    }

    private static void safeAdd(Fridge fridge, String name, int weight, String drawerType) {
        try {
            fridge.addProduct(name, weight, drawerType);
            System.out.println("Hinzugefügt: " + name + " -> " + drawerType + " (" + weight + "g)");
        } catch (Exception e) {
            System.out.println("Konnte NICHT hinzufügen: " + name + " -> " + drawerType
                    + " (" + weight + "g) | Grund: " + e.getMessage());
        }
    }
}