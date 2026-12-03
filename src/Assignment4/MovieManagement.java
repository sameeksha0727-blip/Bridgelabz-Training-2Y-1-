package LinkedList.Assignment4;

import java.util.Scanner;

public class MovieManagement {

    static class Node {
        String title, director;
        int year;
        double rating;
        Node prev, next;

        Node(String t, String d, int y, double r) {
            title = t;
            director = d;
            year = y;
            rating = r;
        }
    }

    static Node head, tail;

    static void addEnd(String t, String d, int y, double r) {
        Node newNode = new Node(t, d, y, r);

        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    static void addBeginning(String t, String d, int y, double r) {
        Node newNode = new Node(t, d, y, r);

        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
    }

    static void delete(String title) {
        Node temp = head;

        while (temp != null && !temp.title.equalsIgnoreCase(title)) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Movie not found.");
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

        System.out.println("Movie deleted.");
    }

    static void searchDirector(String director) {
        Node temp = head;

        while (temp != null) {
            if (temp.director.equalsIgnoreCase(director)) {
                System.out.println(temp.title + " " + temp.rating);
            }
            temp = temp.next;
        }
    }

    static void updateRating(String title, double rating) {
        Node temp = head;

        while (temp != null) {
            if (temp.title.equalsIgnoreCase(title)) {
                temp.rating = rating;
                System.out.println("Rating updated.");
                return;
            }
            temp = temp.next;
        }

        System.out.println("Movie not found.");
    }

    static void displayForward() {
        Node temp = head;

        while (temp != null) {
            System.out.println(temp.title + " " + temp.director
                    + " " + temp.year + " " + temp.rating);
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

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        addEnd("Avatar", "James Cameron", 2009, 8.5);
        addEnd("Titanic", "James Cameron", 1997, 9.0);

        System.out.println("Movies Forward:");
        displayForward();

        System.out.println("Movies Reverse:");
        displayReverse();

        System.out.print("Enter movie title to delete: ");
        delete(sc.nextLine());

        System.out.println("Updated Movie List:");
        displayForward();

        sc.close();
    }
}
