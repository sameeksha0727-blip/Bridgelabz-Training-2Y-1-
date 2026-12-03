package Stack.Leetcode;

import java.util.*;

public class Leetcode_225 {

    static Queue<Integer> q1 = new LinkedList<>();
    static Queue<Integer> q2 = new LinkedList<>();

    public static void push(int x) {
        q2.add(x);

        while (!q1.isEmpty()) {
            q2.add(q1.remove());
        }

        Queue<Integer> temp = q1;
        q1 = q2;
        q2 = temp;
    }

    public static int pop() {
        return q1.remove();
    }

    public static int top() {
        return q1.peek();
    }

    public static boolean empty() {
        return q1.isEmpty();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of operations: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Top");
            System.out.println("4. Empty");

            int choice = sc.nextInt();

              switch (choice) {
                    case 1:
                    System.out.print("Enter value: ");
                    int x = sc.nextInt();
                    push(x);
                    break;

                    case 2:
                        if (!empty())
                            System.out.println(pop());
                        else
                            System.out.println("Stack is empty");
                        break;

                    case 3:
                        if (!empty())
                            System.out.println(top());
                        else
                            System.out.println("Stack is empty");
                        break;

                    case 4:
                        System.out.println(empty());
                        break;

                    default:
                        System.out.println("Invalid choice");
              }
        }
    }
}

