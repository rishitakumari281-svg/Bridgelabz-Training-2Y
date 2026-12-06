import java.util.*;

public class SortStackRecursion {

    static void insertSorted(Stack<Integer> s, int x) {

        if (s.isEmpty() || x >= s.peek()) {
            s.push(x);
            return;
        }

        int temp = s.pop();

        insertSorted(s, x);

        s.push(temp);
    }

    static void sortStack(Stack<Integer> s) {

        if (s.isEmpty()) {
            return;
        }

        int x = s.pop();

        sortStack(s);

        insertSorted(s, x);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Stack<Integer> s = new Stack<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter stack elements:");

        for (int i = 0; i < n; i++) {
            s.push(sc.nextInt());
        }

        sortStack(s);

        System.out.println("Sorted stack:");

        while (!s.isEmpty()) {
            System.out.print(s.pop() + " ");
        }

        sc.close();
    }
}