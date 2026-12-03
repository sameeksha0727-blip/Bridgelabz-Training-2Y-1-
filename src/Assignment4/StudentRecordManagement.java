package LinkedList.Assignment4;

import java.util.Scanner;

public class StudentRecordManagement {

    static class Node {
        int roll;
        String name;
        int age;
        String grade;
        Node next;

        Node(int roll, String name, int age, String grade) {
            this.roll = roll;
            this.name = name;
            this.age = age;
            this.grade = grade;
        }
    }

    static Node head;

    static void addBeginning(int r, String n, int a, String g) {
        Node newNode = new Node(r, n, a, g);
        newNode.next = head;
        head = newNode;
    }

    static void addEnd(int r, String n, int a, String g) {
        Node newNode = new Node(r, n, a, g);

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

    static void addPosition(int r, String n, int a, String g, int pos) {
        if (pos <= 1 || head == null) {
            addBeginning(r, n, a, g);
            return;
        }

        Node temp = head;
        for (int i = 1; i < pos - 1 && temp.next != null; i++) {
            temp = temp.next;
        }

        Node newNode = new Node(r, n, a, g);
        newNode.next = temp.next;
        temp.next = newNode;
    }

    static void delete(int roll) {
        if (head == null) return;

        if (head.roll == roll) {
            head = head.next;
            return;
        }

        Node temp = head;
        while (temp.next != null && temp.next.roll != roll) {
            temp = temp.next;
        }

        if (temp.next != null) {
            temp.next = temp.next.next;
            System.out.println("Student deleted.");
        } else {
            System.out.println("Student not found.");
        }
    }

    static void search(int roll) {
        Node temp = head;

        while (temp != null) {
            if (temp.roll == roll) {
                System.out.println("Name: " + temp.name);
                System.out.println("Age: " + temp.age);
                System.out.println("Grade: " + temp.grade);
                return;
            }
            temp = temp.next;
        }

        System.out.println("Student not found.");
    }

    static void updateGrade(int roll, String grade) {
        Node temp = head;

        while (temp != null) {
            if (temp.roll == roll) {
                temp.grade = grade;
                System.out.println("Grade updated.");
                return;
            }
            temp = temp.next;
        }

        System.out.println("Student not found.");
    }

    static void display() {
        Node temp = head;

        if (temp == null) {
            System.out.println("No student records.");
            return;
        }

        while (temp != null) {
            System.out.println(temp.roll + " " + temp.name + " "
                    + temp.age + " " + temp.grade);
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        addEnd(101, "Aman", 20, "A");
        addEnd(102, "Riya", 19, "B");

        display();

        System.out.print("Enter roll number to search: ");
        search(sc.nextInt());

        System.out.print("Enter roll number to update: ");
        int roll = sc.nextInt();

        System.out.print("Enter new grade: ");
        updateGrade(roll, sc.next());

        display();

        sc.close();
    }
}
