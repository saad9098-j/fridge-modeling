# Kühlschrankverwaltung – OOP Projekt

## Projektbeschreibung

Dieses Projekt implementiert eine einfache objektorientierte Simulation eines Kühlschranks mit mehreren Fächern.
Produkte können hinzugefügt und entfernt werden. Zusätzlich werden Gewichtsrestriktionen sowohl für den gesamten Kühlschrank als auch für einzelne Fächer berücksichtigt.

Ein besonderes Verhalten besitzt das **Eisfach**: Produkte werden dort nach dem Stack-Prinzip (LIFO) verwaltet.
Das bedeutet, dass beim Entfernen eines Produkts zuerst alle später eingelegten Produkte temporär entfernt und anschließend wieder zurückgelegt werden.

---

## Projektstruktur

### Zentrale Klassen

#### `Fridge`

Repräsentiert den gesamten Kühlschrank.

Verantwortlichkeiten:

* Verwaltung aller Fächer (`MyList<Drawer>`)
* Überprüfung des Gesamtgewichts
* Zugreifen auf das Fach eines Produktes nach Produktnamen
* Hinzufügen und Entfernen von Produkten
* Ausgabe des Inhalts

---

#### `Drawer`

Repräsentiert ein einzelnes Fach.

Verantwortlichkeiten:

* Verwaltung der enthaltenen Produkte (`MyList<Product>`)
* Überwachung des Fachgewichts
* Zugriff auf Produkte nach Namen

---

#### `Product`

Repräsentiert ein einzelnes Produkt mit:

* Name
* Gewicht
* Zugeordnetem Fachtyp

Diese Klasse ist bewusst einfach gehalten und dient als Datenobjekt.

---

### Eigene Datenstruktur

#### `MyList<T>`

Selbst implementierte einfach verkettete Liste.

Funktionen:

* Einfügen am Anfang/Ende
* Entfernen am Anfang/Ende
* Zugriff auf Kopf der Liste

Diese Struktur wurde implementiert, um das Verständnis grundlegender Datenstrukturen zu demonstrieren und auf eingebaute Array-basierte Container zu verzichten.

---

#### `MyNode<T>`

Listenknoten bestehend aus:

* gespeicherten Daten
* Referenz auf nächsten Knoten

Dient als Grundlage für `MyList`.

---

## Eisfach-Logik

Produkte im Eisfach werden nach dem **Stack-Prinzip** behandelt:

1. Produkte werden oben auf den Stapel gelegt
2. Beim Entfernen eines Produkts werden alle darüberliegenden temporär entfernt
3. Zielprodukt wird entfernt
4. Temporäre Produkte werden wieder eingelegt

Dies simuliert das reale Verhalten eines Gefrierfachs.

---

## UML-Diagramm

Das Klassendiagramm zeigt Beziehungen zwischen den Komponenten:

* `Fridge` besitzt eine Liste von `Drawer`
* `Drawer` besitzt eine Liste von `Product`
* `MyList` besteht aus `MyNode`

![](./Klassendiagramm.png)
![](./Datenstruktur.png)

---
## Technische Informationen

### Projekttyp

Dieses Projekt ist ein **reines Java-Konsolenprojekt** ohne Build-Framework (kein Maven/Gradle).
Es wurde als Standard-Java-Projekt in einer IDE erstellt (z. B. IntelliJ IDEA) und besteht ausschließlich aus `.java`-Quelldateien, die direkt kompiliert und ausgeführt werden können.

Die Projektstruktur basiert auf objektorientierten Prinzipien und enthält keine externen Abhängigkeiten oder Bibliotheken.

---

### Entwicklungsumgebung

Das Projekt wurde entwickelt mit:

* **Programmiersprache:** Java
* **Java Version:** Java 17 oder neuer (empfohlen)
* **IDE:** IntelliJ IDEA (oder kompatible Java IDE)

Das Projekt sollte auf allen Systemen mit installiertem Java JDK lauffähig sein.

---

### Voraussetzungen

Zum Kompilieren und Ausführen wird benötigt:

* Installiertes **Java Development Kit (JDK)**
* Zugriff auf die Kommandozeile / Terminal

Version prüfen:

```bash
java -version
javac -version
# javac 22.0.1
# java version "22.0.1" 2024-04-16
```

---

## Ausführen
Ein Minibeispiel zum Verhalten ist im Main hinterlegt. Für die Ausführung das Projekt in einen IDE importieren und ausführen oder im Terminal mit:
```bash
java src/Main.java
```

---

## Nutzung von KI-Werkzeugen

Zur Unterstützung bei Verständnisfragen zu Datenstrukturen, Debugging sowie zur Verbesserung der Codequalität wurden KI-Werkzeuge konsultiert.
Die finale Implementierung wurde eigenständig verstanden, angepasst und integriert. Siehe [Chatverlauf]()

---

## Fazit

Dieses Projekt demonstriert:

* Objektorientiertes Design
* Eigene Implementierung von Datenstrukturen
* Umgang mit Referenzen und Speicherstrukturen
* Modellierung realer Einschränkungen durch Logikregeln
* Erstellung von UML-Dokumentation

---

## Künftige Optimierungen
* Unit Tests
* Effizienz der Datenstruktur erhöhen
* Mehr Modellierungsoptionen erlauben
* GUI

---
