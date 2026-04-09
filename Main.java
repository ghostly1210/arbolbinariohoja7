import java.io.*;

public class Main {

    public static void main(String[] args) {
        String dictFile = args.length > 0 ? args[0] : "diccionario.txt";
        String textFile = args.length > 1 ? args[1] : "texto.txt";

        Dictionary dictionary = new Dictionary();

        System.out.println("=== Cargando diccionario desde: " + dictFile + " ===");
        try {
            dictionary.loadFromFile(dictFile);
            System.out.println("Palabras cargadas: " + dictionary.getSize());
        } catch (IOException e) {
            System.err.println("Error al leer " + dictFile + ": " + e.getMessage());
            return;
        }

        System.out.println("\n=== Recorrido In-Order (orden alfabético francés) ===");
        dictionary.printInOrder();

        System.out.println("\n=== Traducción de: " + textFile + " ===");
        try {
            dictionary.translateFile(textFile);
        } catch (IOException e) {
            System.err.println("Error al leer " + textFile + ": " + e.getMessage());
        }
    }
}