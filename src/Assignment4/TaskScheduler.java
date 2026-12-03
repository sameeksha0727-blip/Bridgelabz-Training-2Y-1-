package LinkedList.Assignment4;

import java.util.Scanner;

public class TaskScheduler {

    static class Node {
        int id, priority;
        String name, dueDate;
        Node next;

        Node(int id, String name, int priority, String date) {
            this.id = id;
            this.name = name;
            this.priority = priority;
            this.dueDate = date;
        }
    }

    static Node head, current;

    static void addEnd(int id, String name, int p, String date) {
        Node newNode = new Node(id, name, p, date);

        if (head == null) {
            head = newNode;
            newNode.next = head;
            current = head;
            return;
        }

        Node temp = head;
        while (temp.next != head) {
            temp = temp.next;
        }

        temp.next = newNode;
        newNode.next = head;
    }

    static void addBeginning(int id, String name, int p, String date) {
        Node newNode = new Node(id, name, p, date);

        if (head == null) {
            head = newNode;
            newNode.next = head;
            current = head;
            return;
        }

        Node temp = head;
        while (temp.next != head) {
            temp = temp.next;
        }

        newNode.next = head;
        temp.next = newNode;
        head = newNode;
    }

    static void delete(int id) {
        if (head == null) return;

        Node temp = head;
        Node prev = null;

        do {
            if (temp.id == id) {
                if (temp == head && temp.next == head) {
                    head = current = null;
                    return;
                }

                if (prev == null) {
                    Node last = head;
                    while (last.next != head) {
                        last = last.next;
                    }
                    head = head.next;
                    last.next = head;
                } else {
                    prev.next = temp.next;
                }

                if (current == temp) {
                    current = temp.next;
                }

                return;
            }

            prev = temp;
            temp = temp.next;

        } while (temp != head);

        System.out.println("Task not found.");
    }

    static void nextTask() {
        if (current == null) {
            System.out.println("No tasks.");
            return;
        }

        System.out.println("Current Task: " + current.name);
        current = current.next;
    }

    static void display() {
        if (head == null) return;

        Node temp = head;

        do {
            System.out.println(temp.id + " " + temp.name
                    + " " + temp.priority + " " + temp.dueDate);
            temp = temp.next;
        } while (temp != head);
    }

    static void searchPriority(int p) {
        if (head == null) return;

        Node temp = head;

        do {
            if (temp.priority == p) {
                System.out.println(temp.name);
            }
            temp = temp.next;
        } while (temp != head);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        addEnd(1, "Assignment", 1, "10-12-2026");
        addEnd(2, "Project", 2, "15-12-2026");
        addEnd(3, "Study", 3, "20-12-2026");

        System.out.println("All Tasks:");
        display();

        nextTask();
        nextTask();

        System.out.print("Enter Task ID to delete: ");
        delete(sc.nextInt());

        System.out.println("Updated Tasks:");
        display();

        sc.close();
    }
}

