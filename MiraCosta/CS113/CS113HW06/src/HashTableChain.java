import java.util.*;

/**
 * HashTableChain class implementing the Map interface using chaining for collision resolution.
 * @param <K> the type of keys maintained by this map
 * @param <V> the type of mapped values
 */
public class HashTableChain<K, V> implements Map<K, V> {

    private static class Entry<K, V> {
        private final K key;
        private V value;
        Entry<K, V> next; // Pointer to the next entry in the chain

        Entry(K key, V value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }

        // Getters, setters, and possibly equals() and hashCode(), depending on your implementation
    }

    private Entry<K, V>[] table;

    private int size; // number of key-value pairs
    private static final int INITIAL_CAPACITY = 16;
    private static final double LOAD_FACTOR_THRESHOLD = 0.75;

    public HashTableChain() {
        table = (Entry<K, V>[]) new Entry[INITIAL_CAPACITY];
        size = 0;
    }

    @Override
    public int size() {
        return size; // Placeholder
    }

    @Override
    public boolean isEmpty() {
        return size == 0; // Placeholder
    }

    @Override
    public boolean containsKey(Object key) {
        if (key == null) return false; //checks for null keys

        //finds the index of the key
        int index = Math.abs(key.hashCode()) % table.length;
        Entry<K, V> current = table[index];

        //loops through the bucket and returns true if it contains
        while (current != null) {
            if (current.key.equals(key)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    @Override
    public boolean containsValue(Object value) {
        if (value == null) return false; //checks for null keys

        //loops through each bucket to find value
        for (Entry<K, V> bucket : table) {
            Entry<K, V> current = bucket;
            while (current != null) {
                if (current.value.equals(value)) {
                    return true;
                }
                current = current.next;
            }
        }
        return false;
    }

    @Override
    public V get(Object key) {
        //null check
        if (key == null) return null;

        //get index
        int index = Math.abs(key.hashCode()) % table.length;
        Entry<K, V> current = table[index];

        //loop through buckets
        while (current != null) {
            if (current.key.equals(key)) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    @Override
    public V put(K key, V value) {
        int index = Math.abs(key.hashCode()) % table.length;
        Entry<K, V> current = table[index];

        while (current != null) {
            if (current.key.equals(key)) {
                V oldValue = current.value;
                current.value = value;
                return oldValue;
            }
            current = current.next;
        }

        Entry<K, V> entry = new Entry<>(key, value);
        entry.next = table[index];
        table[index] = entry;
        size++;
        if ((double) size / table.length > LOAD_FACTOR_THRESHOLD) {
            resize();
        }
        return null;
    }



    @Override
    public V remove(Object key) {
        int index = Math.abs(key.hashCode()) % table.length; // generate key

        Entry<K, V> current = table[index]; // get current value in bucket
        Entry<K, V> prev = null; // set previous to null as we are at the start

        // loop through the bucket
        while (current != null) {
            if (current.key.equals(key)) {
                if (prev == null) {
                    table[index] = current.next;
                } else {
                    prev.next = current.next;
                }
                size--;
                return current.value;

            }
            prev = current;
            current = current.next;
        }
        return null;
    }

    @Override
    public void putAll(Map<? extends K, ? extends V> m) {
        for (Map.Entry<? extends K, ? extends V> entry : m.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override
    public void clear() {
        Arrays.fill(table, null);
        size = 0;
    }

    @Override
    public Set<K> keySet() {
        Set<K> keySet = new HashSet<>();

        for (Entry<K, V> bucket : table) {
            Entry<K, V> current = bucket;
            while (current != null) {
                keySet.add(current.key);
                current = current.next;
            }
        }
        return keySet; // Placeholder
    }

    @Override
    public Collection<V> values() {
        Collection<V> values = new ArrayList<>();
        for (Entry<K, V> bucket : table) {
            Entry<K, V> current = bucket;
            while (current != null) {
                values.add(current.value);
                current = current.next;
            }
        }
        return values; // Placeholder
    }

    @Override
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> result = new HashSet<>();
        for (Entry<K, V> bucket : table) {
            Entry<K, V> current = bucket;
            while (current != null) {
                result.add(new AbstractMap.SimpleEntry<>(current.key, current.value));
                current = current.next;
            }
        }
        return result;
    }
    @Override
    public int hashCode() {
        int h = 0;
        for (Map.Entry<K, V> entry : entrySet()) {
            h += entry.hashCode();
        }
        return h;
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) return true;
        if (!(o instanceof Map)) return false;
        Map<?, ?> other = (Map<?, ?>) o;
        if (other.size() != size) return false;

        try {
            for (Entry<K, V> bucket : table) {
                Entry<K, V> current = bucket;
                while (current != null) {
                    K key = current.key;
                    V value = current.value;
                    if (!other.containsKey(key)) return false;
                    if (!Objects.equals(value, other.get(key))) return false;
                    current = current.next;
                }
            }
        } catch (ClassCastException | NullPointerException e) {
            return false;
        }
        return true;
    }

    private void resize() {
        Entry<K, V>[] oldTable = table;
        table = (Entry<K, V>[]) new Entry[oldTable.length * 2];
        size = 0; // will recount size during reinsertion

        for (Entry<K, V> bucket : oldTable) {
            Entry<K, V> current = bucket;
            while (current != null) {
                put(current.key, current.value); // reinserts and updates size
                current = current.next;
            }
        }
    }



}
