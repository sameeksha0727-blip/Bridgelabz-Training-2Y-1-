package LinkedList.Assignment4;

import java.util.Scanner;

public class UndoRedoEditor {

    static class Node {
        String text;
        Node prev, next;

        Node(String text) {
            this.text = text;
        }
    }

    static Node head, current, tail;
    static int size = 0;
    static final int LIMIT = 10;

    static void addState(String text) {
        if (current != null) {
            current.next = null;
            tail = current;
        }

        Node newNode = new Node(text);

        if (head == null) {
            head = current = tail = newNode;
        } else {
            current.next = newNode;
            newNode.prev = current;
            current = tail = newNode;
        }

        size++;

        if (size > LIMIT) {
            head = head.next;
            head.prev = null;
            size--;
        }
    }

    static void undo() {
        if (current != null && current.prev != null) {
            current = current.prev;
            System.out.println("Undo successful.");
        } else {
            System.out.println("Nothing to undo.");
        }
    }

    static void redo() {
        if (current != null && current.next != null) {
            current = current.next;
            System.out.println("Redo successful.");
        } else {
            System.out.println("Nothing to redo.");
        }
    }

    static void display() {
        if (current == null) {
            System.out.println("Empty text.");
        } else {
            System.out.println("Current Text: " + current.text);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        addState("Hello");
        addState("Hello World");
        addState("Hello World Java");

        display();

        undo();
        display();

        redo();
        display();

        System.out.print("Enter new text: ");
        addState(sc.nextLine());

        display();

        sc.close();
    }
}
