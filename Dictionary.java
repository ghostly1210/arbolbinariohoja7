import java.io.*;
import java.util.List;

public class Dictionary {

    private BinaryTree<Association<String, String>> bst;

    public Dictionary() {
        bst = new BinaryTree<>();
    }

     * @param filename Ruta al archivo
    public void loadFromFile(String filename) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(filename));
        String line;
        while ((line = reader.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) continue;
            Association<String, String> assoc = parseLine(line);
            if (assoc != null) {
                bst.insert(assoc);
            }
        }
        reader.close();
    }

    private Association<String, String> parseLine(String line) {
        if (line.startsWith("(") && line.endsWith(")")) {
            line = line.substring(1, line.length() - 1);
        }
        String[] parts = line.split(",", 2);
        if (parts.length != 2) return null;
        String french = parts[0].trim().toLowerCase();
        String spanish = parts[1].trim().toLowerCase();
        return new Association<>(french, spanish);
    }

    public void insert(String french, String spanish) {
        bst.insert(new Association<>(french.toLowerCase(), spanish.toLowerCase()));
    }
     * @param frenchWord Palabra en francés
     * @return La palabra en español, o null si no existe
    public String translate(String frenchWord) {
        Association<String, String> key = new Association<>(frenchWord.toLowerCase(), null);
        Association<String, String> result = bst.search(key);
        return result != null ? result.getValue() : null;
    }

     * @param text Texto en francés
     * @return Texto traducido al español
    public String translateText(String text) {
        String[] tokens = text.split("(?<=\\s)|(?=\\s)");
        StringBuilder sb = new StringBuilder();

        for (String rawToken : text.split(" ")) {
            if (rawToken.isEmpty()) continue;

            String word = rawToken.replaceAll("[^a-zA-ZÀ-ÿ'-]", "");
            String punctuation = rawToken.substring(word.length());

            String translation = translate(word);
            if (translation != null) {
                sb.append(translation);
            } else {
                sb.append("*").append(rawToken.replaceAll("[.,!?;:]", "")).append("*");
                punctuation = rawToken.replaceAll("[a-zA-ZÀ-ÿ'-]", "");
            }
            sb.append(punctuation).append(" ");
        }

        return sb.toString().trim();
    }

    public void printInOrder() {
        List<Association<String, String>> items = bst.inOrder();
        StringBuilder sb = new StringBuilder();
        for (Association<String, String> a : items) {
            sb.append(a).append(" ");
        }
        System.out.println(sb.toString().trim());
    }


    public void translateFile(String filename) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(filename));
        String line;
        while ((line = reader.readLine()) != null) {
            System.out.println(translateText(line));
        }
        reader.close();
    }

    public BinaryTree<Association<String, String>> getBST() {
        return bst;
    }

    public int getSize() {
        return bst.getSize();
    }
}