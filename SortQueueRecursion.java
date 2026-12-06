import java.util.*;

public class SortQueueRecursion {

    static void sortQueue(Queue<Integer> q) {

        if (q.isEmpty()) {
            return;
        }

        int x = q.remove();

        sortQueue(q);

        insertSorted(q, x);
    }

    static void insertSorted(Queue<Integer> q, int x) {

        if (q.isEmpty()) {
            q.add(x);
            return;
        }

        int size = q.size();
        boolean inserted = false;

        for (int i = 0; i < size; i++) {

            int temp = q.remove();

            if (!inserted && x <= temp) {
                q.add(x);
                inserted = true;
            }

            q.add(temp);
        }

        if (!inserted) {
            q.add(x);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Queue<Integer> q = new LinkedList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter queue elements:");

        for (int i = 0; i < n; i++) {
            q.add(sc.nextInt());
        }

        sortQueue(q);

        System.out.println("Sorted queue:");

        while (!q.isEmpty()) {
            System.out.print(q.remove() + " ");
        }

        sc.close();
    }
}