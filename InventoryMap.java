public class InventoryMap<K, V> {

    // Nodo interno para manejar colisiones (lista enlazada)
    private static class Entry<K, V> {
        K key;
        V value;
        Entry<K, V> next;

        Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    // Arreglo de buckets (tabla hash)
    private Entry<K, V>[] buckets;
    private int capacity;

    @SuppressWarnings("unchecked")
    public InventoryMap(int capacity) {
        this.capacity = capacity;
        // Inicializa la tabla con la capacidad indicada
        this.buckets = (Entry<K, V>[]) new Entry[capacity];
    }

    // Calcula el indice del bucket usando el hash de la clave
    private int hash(K key) {
        return Math.abs(key.hashCode()) % capacity;
    }

    // Inserta o actualiza un par clave-valor
    public void put(K key, V value) {
        int index = hash(key);
        Entry<K, V> current = buckets[index];

        // Si el bucket esta vacio, se inserta directamente
        if (current == null) {
            buckets[index] = new Entry<>(key, value);
            return;
        }

        // Recorre la lista enlazada para buscar la clave
        while (true) {
            if (current.key.equals(key)) {
                // Si la clave existe, se actualiza el valor
                current.value = value;
                return;
            }
            if (current.next == null) break;
            current = current.next;
        }

        // Agrega un nuevo nodo al final si la clave no existe
        current.next = new Entry<>(key, value);
    }

    // Obtiene el valor asociado a una clave
    public V get(K key) {
        int index = hash(key);
        Entry<K, V> current = buckets[index];

        // Busca la clave dentro del bucket correspondiente
        while (current != null) {
            if (current.key.equals(key)) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }
}
