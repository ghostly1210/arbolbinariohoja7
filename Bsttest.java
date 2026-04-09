
public class BSTTest {

    private static int passed = 0;
    private static int failed = 0;

    private static void assertEquals(Object expected, Object actual, String testName) {
        if ((expected == null && actual == null) ||
            (expected != null && expected.equals(actual))) {
            System.out.println("  [PASS] " + testName);
            passed++;
        } else {
            System.out.println("  [FAIL] " + testName);
            System.out.println("         Esperado: " + expected + " | Obtenido: " + actual);
            failed++;
        }
    }

    private static void assertNull(Object actual, String testName) {
        if (actual == null) {
            System.out.println("  [PASS] " + testName);
            passed++;
        } else {
            System.out.println("  [FAIL] " + testName + " (esperaba null, obtuvo: " + actual + ")");
            failed++;
        }
    }

    private static void assertTrue(boolean condition, String testName) {
        if (condition) {
            System.out.println("  [PASS] " + testName);
            passed++;
        } else {
            System.out.println("  [FAIL] " + testName);
            failed++;
        }
    }


    private static void testInsertAndSize() {
        System.out.println("\n>> testInsertAndSize");
        BinaryTree<Association<String, String>> bst = new BinaryTree<>();
        assertEquals(0, bst.getSize(), "Árbol vacío tiene size 0");

        bst.insert(new Association<>("maison", "casa"));
        assertEquals(1, bst.getSize(), "Size = 1 tras primer insert");

        bst.insert(new Association<>("chien", "perro"));
        bst.insert(new Association<>("ville", "pueblo"));
        assertEquals(3, bst.getSize(), "Size = 3 tras tres inserts");
    }

    private static void testInsertDuplicate() {
        System.out.println("\n>> testInsertDuplicate (actualizar valor)");
        BinaryTree<Association<String, String>> bst = new BinaryTree<>();
        bst.insert(new Association<>("oui", "si"));
        bst.insert(new Association<>("oui", "sí (actualizado)"));

        assertEquals(1, bst.getSize(), "Duplicado no aumenta el tamaño");

        Association<String, String> found = bst.search(new Association<>("oui", null));
        assertEquals("sí (actualizado)", found.getValue(), "Valor actualizado correctamente");
    }

    private static void testSearchExistingKey() {
        System.out.println("\n>> testSearchExistingKey");
        BinaryTree<Association<String, String>> bst = new BinaryTree<>();
        bst.insert(new Association<>("femme", "mujer"));
        bst.insert(new Association<>("devoirs", "tarea"));
        bst.insert(new Association<>("ville", "pueblo"));

        Association<String, String> result = bst.search(new Association<>("devoirs", null));
        assertTrue(result != null, "Encuentra 'devoirs' en el árbol");
        assertEquals("tarea", result.getValue(), "Traducción correcta de 'devoirs' → 'tarea'");

        result = bst.search(new Association<>("ville", null));
        assertEquals("pueblo", result.getValue(), "Traducción correcta de 'ville' → 'pueblo'");
    }

    private static void testSearchMissingKey() {
        System.out.println("\n>> testSearchMissingKey");
        BinaryTree<Association<String, String>> bst = new BinaryTree<>();
        bst.insert(new Association<>("maison", "casa"));

        Association<String, String> result = bst.search(new Association<>("inconnu", null));
        assertNull(result, "Devuelve null para clave inexistente");
    }

    private static void testSearchEmptyTree() {
        System.out.println("\n>> testSearchEmptyTree");
        BinaryTree<Association<String, String>> bst = new BinaryTree<>();
        Association<String, String> result = bst.search(new Association<>("oui", null));
        assertNull(result, "Árbol vacío devuelve null en búsqueda");
    }

    private static void testInOrderSorted() {
        System.out.println("\n>> testInOrderSorted");
        BinaryTree<Association<String, String>> bst = new BinaryTree<>();
        bst.insert(new Association<>("oui",     "si"));
        bst.insert(new Association<>("maison",  "casa"));
        bst.insert(new Association<>("devoirs", "tarea"));
        bst.insert(new Association<>("femme",   "mujer"));
        bst.insert(new Association<>("chien",   "perro"));
        bst.insert(new Association<>("ville",   "pueblo"));

        java.util.List<Association<String, String>> order = bst.inOrder();
        String[] expected = {"chien", "devoirs", "femme", "maison", "oui", "ville"};
        boolean correct = true;
        for (int i = 0; i < expected.length; i++) {
            if (!order.get(i).getKey().equals(expected[i])) {
                correct = false;
                break;
            }
        }
        assertTrue(correct, "In-Order produce orden alfabético correcto");
    }

    private static void testInsertManyAndHeight() {
        System.out.println("\n>> testInsertManyAndHeight");
        BinaryTree<Association<String, String>> bst = new BinaryTree<>();
        String[] words = {"manger", "boire", "dormir", "jouer", "parler",
                          "aimer", "avoir", "être", "faire", "voir"};
        for (String w : words) bst.insert(new Association<>(w, "traducción_" + w));
        assertEquals(words.length, bst.getSize(), "Size correcto tras insertar " + words.length + " palabras");
        assertTrue(bst.height() > 0, "Árbol tiene altura positiva");
    }


    private static void testDictionaryTranslate() {
        System.out.println("\n>> testDictionaryTranslate");
        Dictionary dict = new Dictionary();
        dict.insert("oui",    "si");
        dict.insert("maison", "casa");
        dict.insert("chien",  "perro");

        assertEquals("si",    dict.translate("oui"),    "Traduce 'oui' → 'si'");
        assertEquals("casa",  dict.translate("maison"), "Traduce 'maison' → 'casa'");
        assertEquals("perro", dict.translate("chien"),  "Traduce 'chien' → 'perro'");
        assertNull(dict.translate("inconnu"),            "Devuelve null para palabra desconocida");
    }

    private static void testDictionaryCaseInsensitive() {
        System.out.println("\n>> testDictionaryCaseInsensitive");
        Dictionary dict = new Dictionary();
        dict.insert("Femme", "mujer");

        assertEquals("mujer", dict.translate("femme"), "Búsqueda lowercase");
        assertEquals("mujer", dict.translate("FEMME"), "Búsqueda uppercase");
        assertEquals("mujer", dict.translate("Femme"), "Búsqueda mixed-case");
    }

    private static void testDictionaryTranslateText() {
        System.out.println("\n>> testDictionaryTranslateText");
        Dictionary dict = new Dictionary();
        dict.insert("femme",   "mujer");
        dict.insert("devoirs", "tarea");
        dict.insert("ville",   "pueblo");

        String result = dict.translateText("La femme me a demandé de faire mes devoirs sur ma ville.");
        assertTrue(result.contains("mujer"),   "Contiene 'mujer'");
        assertTrue(result.contains("tarea"),   "Contiene 'tarea'");
        assertTrue(result.contains("pueblo"),  "Contiene 'pueblo'");
        assertTrue(result.contains("*La*") || result.contains("*la*"), "Desconocida encerrada en asteriscos");
    }


    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║   PRUEBAS UNITARIAS — BST Dictionary         ║");
        System.out.println("╚══════════════════════════════════════════════╝");

        testInsertAndSize();
        testInsertDuplicate();
        testSearchExistingKey();
        testSearchMissingKey();
        testSearchEmptyTree();
        testInOrderSorted();
        testInsertManyAndHeight();

        testDictionaryTranslate();
        testDictionaryCaseInsensitive();
        testDictionaryTranslateText();

        int total = passed + failed;
        System.out.println("\n══════════════════════════════════════════════");
        System.out.printf("  Resultado: %d/%d pruebas pasadas%n", passed, total);
        if (failed == 0) {
            System.out.println("  ✔ Todas las pruebas PASARON");
        } else {
            System.out.println("  ✘ " + failed + " prueba(s) FALLARON");
        }
        System.out.println("══════════════════════════════════════════════");
    }
}