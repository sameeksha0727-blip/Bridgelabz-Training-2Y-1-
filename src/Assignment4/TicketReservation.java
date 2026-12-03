package LinkedList.Assignment4;

import java.util.Scanner;

public class TicketReservation {

    static class Node {
        int id, seat;
        String customer, movie, time;
        Node next;

        Node(int id, String c, String m, int s, String t) {
            this.id = id;
            customer = c;
            movie = m;
            seat = s;
            time = t;
        }
    }

    static Node head;

    static void addTicket(int id, String c, String m, int s, String t) {
        Node newNode = new Node(id, c, m, s, t);

        if (head == null) {
            head = newNode;
            newNode.next = head;
            return;
        }

        Node temp = head;

        while (temp.next != head) {
            temp = temp.next;
        }

        temp.next = newNode;
        newNode.next = head;
    }

    static void deleteTicket(int id) {
        if (head == null) return;

        Node temp = head;
        Node prev = null;

        do {
            if (temp.id == id) {
                if (temp == head && temp.next == head) {
                    head = null;
                } else if (temp == head) {
                    Node last = head;

                    while (last.next != head) {
                        last = last.next;
                    }

                    head = head.next;
                    last.next = head;
                } else {
                    prev.next = temp.next;
                }

                System.out.println("Ticket cancelled.");
                return;
            }

            prev = temp;
            temp = temp.next;

        } while (temp != head);

        System.out.println("Ticket not found.");
    }

    static void searchCustomer(String name) {
        if (head == null) return;

        Node temp = head;

        do {
            if (temp.customer.equalsIgnoreCase(name)) {
                System.out.println("Ticket ID: " + temp.id);
                System.out.println("Movie: " + temp.movie);
                System.out.println("Seat: " + temp.seat);
                return;
            }

            temp = temp.next;

        } while (temp != head);

        System.out.println("Customer not found.");
    }

    static void display() {
        if (head == null) {
            System.out.println("No reservations.");
            return;
        }

        Node temp = head;

        do {
            System.out.println(temp.id + " " + temp.customer
                    + " " + temp.movie + " " + temp.seat
                    + " " + temp.time);

            temp = temp.next;

        } while (temp != head);
    }

    static void countTickets() {
        if (head == null) {
            System.out.println("Total Tickets: 0");
            return;
        }

        int count = 0;
        Node temp = head;

        do {
            count++;
            temp = temp.next;
        } while (temp != head);

        System.out.println("Total Tickets: " + count);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        addTicket(101, "Aman", "Avatar", 5, "10:00 AM");
        addTicket(102, "Riya", "Titanic", 6, "12:00 PM");
        addTicket(103, "Rahul", "Avatar", 7, "2:00 PM");

        System.out.println("All Reservations:");
        display();

        countTickets();

        System.out.print("Enter customer name to search: ");
        searchCustomer(sc.nextLine());

        System.out.print("Enter ticket ID to cancel: ");
        deleteTicket(sc.nextInt());

        System.out.println("Updated Reservations:");
        display();

        countTickets();

        sc.close();
    }
}
