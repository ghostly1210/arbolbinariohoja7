public class Association<K extends Comparable<K>, V> implements Comparable<Association<K, V>> {
 
    private K key;
    private V value;
    public Association(K key, V value) {
        this.key = key;
        this.value = value;
    }
 
    public K getKey() {
        return key;
    }
 
    public V getValue() {
        return value;
    }
 
    public void setValue(V value) {
        this.value = value;
    }
    @Override
    public int compareTo(Association<K, V> other) {
        return this.key.compareTo(other.key);
    }
 
    @Override
    public String toString() {
        return "(" + key + ", " + value + ")";
    }
 
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Association)) return false;
        Association<?, ?> other = (Association<?, ?>) obj;
        return key.equals(other.key);
    }
 
    @Override
    public int hashCode() {
        return key.hashCode();
    }
}
