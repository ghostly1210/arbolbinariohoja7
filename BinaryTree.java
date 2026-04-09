import java.util.ArrayList;
import java.util.List;

public class BinaryTree<E extends Comparable<E>> {
 
    // Nodo interno del árbol
    private static class Node<E> {
        E data;
        Node<E> left;
        Node<E> right;
 
        Node(E data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
 
    private Node<E> root;
    private int size;
 
    public BinaryTree() {
        root = null;
        size = 0;
    }
public void insert(E element) {
        root = insertRec(root, element);
    }
 
    private Node<E> insertRec(Node<E> node, E element) {
        if (node == null) {
            size++;
            return new Node<>(element);
        }
        int cmp = element.compareTo(node.data);
        if (cmp < 0) {
            node.left = insertRec(node.left, element);
        } else if (cmp > 0) {
            node.right = insertRec(node.right, element);
        } else {
            // Clave duplicada: actualizar valor
            node.data = element;
        }
        return node;
    }
public List<E> inOrder() {
        List<E> result = new ArrayList<>();
        inOrderRec(root, result);
        return result;
    }
 
    private void inOrderRec(Node<E> node, List<E> result) {
        if (node == null) return;
        inOrderRec(node.left, result);
        result.add(node.data);
        inOrderRec(node.right, result);
    }
 public void printInOrder() {
        List<E> items = inOrder();
        StringBuilder sb = new StringBuilder();
        for (E item : items) {
            sb.append(item).append(" ");
        }
        System.out.println(sb.toString().trim());
    }
 
    public int getSize() {
        return size;
    }
 
    public boolean isEmpty() {
        return root == null;
    }
     public int height() {
        return heightRec(root);
    }
 
    private int heightRec(Node<E> node) {
        if (node == null) return 0;
        return 1 + Math.max(heightRec(node.left), heightRec(node.right));
    }
}