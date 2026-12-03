package Queue.Leetcode;

import java.util.*;

public class Leetcode_232 {

        static Stack<Integer> st1 = new Stack<>();
        static Stack<Integer> st2 = new Stack<>();

        public static void push(int x) {
            st1.push(x);
        }

        public static int pop() {
            peek();
            return st2.pop();
        }

        public static int peek() {
            if (st2.isEmpty()) {
                while (!st1.isEmpty()) {
                    st2.push(st1.pop());
                }
            }
            return st2.peek();
        }

        public static boolean empty() {
            return st1.isEmpty() && st2.isEmpty();
        }

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter number of operations: ");
            int n = sc.nextInt();

            for (int i = 0; i < n; i++) {

                System.out.println("1. Push");
                System.out.println("2. Pop");
                System.out.println("3. Peek");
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
                            System.out.println("Queue is empty");
                        break;

                    case 3:
                        if (!empty())
                            System.out.println(peek());
                        else
                            System.out.println("Queue is empty");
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

