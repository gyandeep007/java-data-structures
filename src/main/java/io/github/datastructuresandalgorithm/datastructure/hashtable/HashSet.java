
package io.github.datastructuresandalgorithm.datastructure.hashtable;

public class HashSet {

    private static final String PRESENT = "PRESENT";

    private final HashMap map = new HashMap(0);

    public boolean add(int value) {
        return map.put(value, PRESENT) == null;
    }

    public boolean contains(int value) {
        return map.containsKey(value);
    }

    public boolean remove(int value) {
        return map.remove(value) != null;
    }

    public int size() {
        return map.size();
    }

    public boolean isEmpty() {
        return map.isEmpty();
    }

    public void clear() {
        map.clear();
    }
}
