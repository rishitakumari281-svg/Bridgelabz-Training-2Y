import java.util.*;

public class CustomHashMap {

    static class MyHashMap {

        private LinkedList<int[]>[] buckets;
        private int size;

        @SuppressWarnings("unchecked")
        MyHashMap() {
            buckets = new LinkedList[10];

            for (int i = 0; i < 10; i++) {
                buckets[i] = new LinkedList<>();
            }

            size = 10;
        }

        int hash(int key) {
            return Math.floorMod(key, size);
        }

        void put(int key, int value) {

            int index = hash(key);

            for (int[] pair : buckets[index]) {
                if (pair[0] == key) {
                    pair[1] = value;
                    return;
                }
            }

            buckets[index].add(new int[]{key, value});
        }

        int get(int key) {

            int index = hash(key);

            for (int[] pair : buckets[index]) {
                if (pair[0] == key) {
                    return pair[1];
                }
            }

            return -1;
        }

        void remove(int key) {

            int index = hash(key);

            Iterator<int[]> it = buckets[index].iterator();

            while (it.hasNext()) {
                int[] pair = it.next();

                if (pair[0] == key) {
                    it.remove();
                    return;
                }
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        MyHashMap map = new MyHashMap();

        System.out.print("Enter number of key-value pairs: ");
        int n = sc.nextInt();

        System.out.println("Enter key and value:");

        for (int i = 0; i < n; i++) {
            int key = sc.nextInt();
            int value = sc.nextInt();

            map.put(key, value);
        }

        System.out.print("Enter key to search: ");
        int key = sc.nextInt();

        System.out.println("Value: " + map.get(key));

        System.out.print("Enter key to delete: ");
        int deleteKey = sc.nextInt();

        map.remove(deleteKey);

        System.out.println("Value after deletion: "
                + map.get(deleteKey));

        sc.close();
    }
}