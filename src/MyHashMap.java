import java.util.*;
import java.util.stream.Stream;

public class MyHashMap<K,V> {

    static class Node<K, V> implements Map.Entry<K, V> {
        final K key;
        V value;
        Node<K, V> next;

        Node(K key, V value, Node<K, V> next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }

        @Override
        public K getKey() {
            return key;
        }

        @Override
        public V getValue() {
            return value;
        }

        @Override
        public V setValue(V value) {
            V old = this.value;
            this.value = value;
            return old;
        }
    }



    private Node<K, V>[] table;
    private int capacity = 10;
    private int size = 0;

    public MyHashMap() {
        table = new Node[capacity];
    }

    private int hash(K key) {
        return (key.hashCode() & 0x7fffffff) % capacity;
    }

    public void put(K key, V value) {
        if (size == capacity ) {
            resize();
        }
        int index = hash(key);
        Node<K, V> head = table[index];
        Node<K, V> current = head;
        while (current != null) {
            if (current.key.equals(key)) {
                current.value = value;
                return;
            }
            current = current.next;
        }
        Node<K, V> newNode = new Node<>(key, value, head);
        table[index] = newNode;
        size++;
    }

    public V get(K key) {
        int index = hash(key);
        Node<K, V> current = table[index];
        while (current != null) {
            if (current.key.equals(key)) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    public void remove(K key) {
        int index = hash(key);
        Node<K, V> current = table[index];
        Node<K, V> prev = null;
        while (current != null) {
            if (current.key.equals(key)) {
                if (prev == null) {
                    table[index] = current.next;
                } else {
                    prev.next = current.next;
                }
                size--;
                return;
            }
            prev = current;
            current = current.next;
        }
    }

    public int size() {
        return size;
    }


    private void resize() {
        int oldCapacity = capacity;
        capacity *= 2;

        System.out.println("Размер мапа увеличен с " +oldCapacity + " до " +capacity);
        Node<K, V>[] oldTable = table;
        table = (Node<K, V>[]) new Node[capacity];
        size = 0;

        for (Node<K, V> node : oldTable) {
            while (node != null) {
                put(node.key, node.value);
                node = node.next;
            }
        }
    }

    //Было интересно добавить стрим
    public Stream<Map.Entry<K, V>> stream() {
        return Arrays.stream(table)
                .filter(Objects::nonNull)
                .flatMap(node -> {
                    List<Map.Entry<K, V>> list = new ArrayList<>();
                    Node<K, V> current = node;
                    while (current != null) {
                        list.add(current);
                        current = current.next;
                    }
                    return list.stream();
                });
    }

}
