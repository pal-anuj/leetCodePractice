// Last updated: 27/12/2026, 12:50:07
class MyHashMap {
    private static class Node {
        int key;
        int val;
        Node next;

        Node(int k, int v, Node n) {
            key = k;
            val = v;
            next = n;
        }
    }

    private static final float LOAD_FACTOR = 0.75f;
    private int size = 0;
    private Node[] table;

    public MyHashMap() {
        table = new Node[16];
        size = 0;
    }

    private int getIndex(int key, int cap) {
        int h = key ^ (key >>> 16); // spread high bits into low bits
        return h & (cap - 1); // fast modulo, works since cap is power of 2
    }

    public void put(int key, int val) {
        int idx = getIndex(key, table.length);

        for (Node n = table[idx]; n != null; n = n.next) {
            if (n.key == key) {
                n.val = val;
                return;
            }
        }
        table[idx] = new Node(key, val, table[idx]);
        size++;
        if (size > table.length * LOAD_FACTOR)
            resize();
    }

    private void resize() {
        Node[] old = table;
        table = new Node[old.length << 1];
        for (Node head : old) {
            for (Node n = head; n != null;) {
                Node next = n.next;
                int idx = getIndex(n.key, table.length);
                n.next = table[idx];
                table[idx] = n;
                n = next;
            }
        }
    }

    public int get(int key) {
        int idx = getIndex(key, table.length);
        for (Node n = table[idx]; n != null; n = n.next) {
            if (n.key == key)
                return n.val;
        }
        return -1;
    }

    public void remove(int key) {
        int idx = getIndex(key, table.length);
        Node prev = null;
        for (Node n = table[idx]; n != null; n = n.next) {
            if (n.key == key) {
                if (prev == null) {
                    table[idx] = n.next;
                } else {
                    prev.next = prev.next.next;
                }
                size--;
                return;
            }
            prev = n;
        }
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,val);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */