package LinkedList.Assignment4;

import java.util.Scanner;

public class InventoryManagement {

    static class Node {
        int id, quantity;
        String name;
        double price;
        Node next;

        Node(int id, String name, int q, double p) {
            this.id = id;
            this.name = name;
            quantity = q;
            price = p;
        }
    }

    static Node head;

    static void addEnd(int id, String name, int q, double p) {
        Node newNode = new Node(id, name, q, p);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
    }

    static void addBeginning(int id, String name, int q, double p) {
        Node newNode = new Node(id, name, q, p);
        newNode.next = head;
        head = newNode;
    }

    static void delete(int id) {
        if (head == null) return;

        if (head.id == id) {
            head = head.next;
            return;
        }

        Node temp = head;

        while (temp.next != null && temp.next.id != id) {
            temp = temp.next;
        }

        if (temp.next != null) {
            temp.next = temp.next.next;
            System.out.println("Item deleted.");
        } else {
            System.out.println("Item not found.");
        }
    }

    static void updateQuantity(int id, int q) {
        Node temp = head;

        while (temp != null) {
            if (temp.id == id) {
                temp.quantity = q;
                System.out.println("Quantity updated.");
                return;
            }
            temp = temp.next;
        }

        System.out.println("Item not found.");
    }

    static void search(int id) {
        Node temp = head;

        while (temp != null) {
            if (temp.id == id) {
                System.out.println(temp.name + " " + temp.quantity
                        + " " + temp.price);
                return;
            }
            temp = temp.next;
        }

        System.out.println("Item not found.");
    }

    static void totalValue() {
        double total = 0;
        Node temp = head;

        while (temp != null) {
            total += temp.quantity * temp.price;
            temp = temp.next;
        }

        System.out.println("Total Inventory Value: " + total);
    }

    static void sortByPrice() {
        for (Node i = head; i != null; i = i.next) {
            for (Node j = i.next; j != null; j = j.next) {
                if (i.price > j.price) {
                    double p = i.price;
                    i.price = j.price;
                    j.price = p;

                    int q = i.quantity;
                    i.quantity = j.quantity;
                    j.quantity = q;

                    int id = i.id;
                    i.id = j.id;
                    j.id = id;

                    String name = i.name;
                    i.name = j.name;
                    j.name = name;
                }
            }
        }
    }

    static void display() {
        Node temp = head;

        while (temp != null) {
            System.out.println(temp.id + " " + temp.name
                    + " " + temp.quantity + " " + temp.price);
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        addEnd(101, "Laptop", 5, 50000);
        addEnd(102, "Mouse", 10, 500);
        addEnd(103, "Keyboard", 8, 1000);

        System.out.println("Inventory:");
        display();

        totalValue();

        sortByPrice();

        System.out.println("Sorted Inventory:");
        display();

        System.out.print("Enter Item ID to search: ");
        search(sc.nextInt());

        sc.close();
    }
}

