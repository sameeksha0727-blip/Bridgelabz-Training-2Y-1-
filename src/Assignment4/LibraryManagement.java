package LinkedList.Assignment4;

import java.util.Scanner;

public class LibraryManagement {

    static class Node {
        int id;
        String title, author, genre;
        boolean available;
        Node prev, next;

        Node(int id, String t, String a, String g, boolean av) {
            this.id = id;
            title = t;
            author = a;
            genre = g;
            available = av;
        }
    }

    static Node head, tail;

    static void addEnd(int id, String t, String a, String g, boolean av) {
        Node newNode = new Node(id, t, a, g, av);

        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    static void delete(int id) {
        Node temp = head;

        while (temp != null && temp.id != id) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Book not found.");
            return;
        }

        if (temp.prev != null)
            temp.prev.next = temp.next;
        else
            head = temp.next;

        if (temp.next != null)
            temp.next.prev = temp.prev;
        else
            tail = temp.prev;

        System.out.println("Book deleted.");
    }

    static void search(String title) {
        Node temp = head;

        while (temp != null) {
            if (temp.title.equalsIgnoreCase(title)) {
                System.out.println("Book ID: " + temp.id);
                System.out.println("Author: " + temp.author);
                System.out.println("Genre: " + temp.genre);
                return;
            }
            temp = temp.next;
        }

        System.out.println("Book not found.");
    }

    static void updateStatus(int id, boolean status) {
        Node temp = head;

        while (temp != null) {
            if (temp.id == id) {
                temp.available = status;
                System.out.println("Availability updated.");
                return;
            }
            temp = temp.next;
        }

        System.out.println("Book not found.");
    }

    static void displayForward() {
        Node temp = head;

        while (temp != null) {
            System.out.println(temp.id + " " + temp.title
                    + " " + temp.author + " " + temp.available);
            temp = temp.next;
        }
    }

    static void displayReverse() {
        Node temp = tail;

        while (temp != null) {
            System.out.println(temp.title);
            temp = temp.prev;
        }
    }

    static void countBooks() {
        int count = 0;
        Node temp = head;

        while (temp != null) {
            count++;
            temp = temp.next;
        }

        System.out.println("Total Books: " + count);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        addEnd(1, "Java", "James Gosling", "Programming", true);
        addEnd(2, "Python", "Guido", "Programming", false);

        System.out.println("Library Books:");
        displayForward();

        countBooks();

        System.out.println("Reverse Order:");
        displayReverse();

        System.out.print("Enter book title to search: ");
        search(sc.nextLine());

        sc.close();
    }
}
