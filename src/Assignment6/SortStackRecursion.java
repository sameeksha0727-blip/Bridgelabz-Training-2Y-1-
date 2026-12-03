package Queue.Assignment6;

import java.util.*;

public class SortStackRecursion {

    static void insertSorted(Stack<Integer> st, int x) {
        if (st.isEmpty() || st.peek() <= x) {
            st.push(x);
            return;
        }

        int temp = st.pop();
        insertSorted(st, x);
        st.push(temp);
    }

    static void sortStack(Stack<Integer> st) {
        if (st.isEmpty()) {
            return;
        }

        int x = st.pop();

        sortStack(st);
        insertSorted(st, x);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Stack<Integer> st = new Stack<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            st.push(sc.nextInt());
        }

        sortStack(st);

        System.out.println("Sorted Stack: " + st);

        sc.close();
    }
}
