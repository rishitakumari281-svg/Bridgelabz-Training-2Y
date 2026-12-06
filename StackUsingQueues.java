import java.util.*;

public class StackUsingQueues {

    static Queue<Integer> q = new LinkedList<>();

    static void push(int x) {

        q.add(x);

        int size = q.size();

        for (int i = 0; i < size - 1; i++) {
            q.add(q.remove());
        }
    }

    static void pop() {

        if (q.isEmpty()) {
            System.out.println("Stack is empty");
        } else {
            System.out.println("Deleted: " + q.remove());
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) {
            push(sc.nextInt());
        }

        System.out.println("Stack elements deleted:");

        pop();
        pop();

        sc.close();
    }
}