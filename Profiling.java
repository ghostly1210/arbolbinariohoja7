import java.util.*;
public class Profiling {

    private static final String CHARS = "abcdefghijklmnopqrstuvwxyz";
    private static final Random RNG = new Random(42); // semilla fija para reproducibilidad

    private static List<String> generateWords(int count) {
        Set<String> set = new LinkedHashSet<>();
        while (set.size() < count) {
            int len = 3 + RNG.nextInt(6);
            StringBuilder sb = new StringBuilder(len);
            for (int i = 0; i < len; i++) sb.append(CHARS.charAt(RNG.nextInt(CHARS.length())));
            set.add(sb.toString());
        }
        return new ArrayList<>(set);
    }

     * @param n       Número de palabras
     * @param warmup  Si es true, no imprime resultados (fase warm-up)
    private static long[] profile(int n, boolean warmup) {
        List<String> words = generateWords(n);

        BinaryTree<Association<String, String>> bst = new BinaryTree<>();

        long startInsert = System.nanoTime();
        for (String w : words) {
            bst.insert(new Association<>(w, "traduccion_" + w));
        }
        long totalInsert = System.nanoTime() - startInsert;
        long avgInsert = totalInsert / n;

        long startSearch = System.nanoTime();
        for (String w : words) {
            bst.search(new Association<>(w, null));
        }
        long totalSearch = System.nanoTime() - startSearch;
        long avgSearch = totalSearch / n;

        List<String> missWords = generateWords(n);  
        long startMiss = System.nanoTime();
        for (String w : missWords) {
            bst.search(new Association<>(w + "zzz", null));  
        }
        long totalMiss = System.nanoTime() - startMiss;
        long avgMiss = totalMiss / n;

        if (!warmup) {
            int height = bst.height();
            double theoreticalLog = Math.log(n) / Math.log(2);
            System.out.printf("│ %,8d │ %,10d ns │ %,10d ns │ %,10d ns │ %4d │ %6.1f │%n",
                    n, avgInsert, avgSearch, avgMiss, height, theoreticalLog);
        }

        return new long[]{avgInsert, avgSearch, avgMiss, bst.height()};
    }

    public static void main(String[] args) {
        int[] sizes = {100, 500, 1_000, 5_000, 10_000, 50_000, 100_000, 200_000};

        System.out.println("╔══════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║              PROFILING — Árbol BST Diccionario Francés-Español               ║");
        System.out.println("╠══════════════════════════════════════════════════════════════════════════════╣");
        System.out.println("║ Metodología: promedio de ns/operación sobre N operaciones. JVM warm-up: 3x  ║");
        System.out.println("╠══════════════════════════════════════════════════════════════════════════════╣");
        System.out.println("║                  Tiempos promedio por operación (nanosegundos)               ║");
        System.out.println("╠══════════════╦════════════════╦════════════════╦════════════════╦══════╦═══════╣");
        System.out.println("║    N (words) ║  insert (avg)  ║ search-hit(avg)║ search-miss(av)║ h    │ log₂N ║");
        System.out.println("╠══════════════╬════════════════╬════════════════╬════════════════╬══════╬═══════╣");

        for (int i = 0; i < 3; i++) profile(10_000, true);

        for (int n : sizes) {
            profile(n, false);
        }

        System.out.println("╚══════════════╩════════════════╩════════════════╩════════════════╩══════╩═══════╝");

        System.out.println();
        System.out.println("Notas de análisis:");
        System.out.println("  • Con palabras aleatorias el árbol permanece aproximadamente balanceado.");
        System.out.println("  • La altura real debería rondar 2–3× log₂(N) para distribución aleatoria.");
        System.out.println("  • Insertar/buscar en orden alfabético produce un árbol degenerado (peor caso O(n)).");
        System.out.println("  • Para garantizar O(log n) en todos los casos se recomienda un árbol AVL o Red-Black.");
    }
}