package LinkedList.Assignment4;

import java.util.*;

public class RoundRobinScheduling {

    static class Node {
        int id, burst;
        Node next;

        Node(int id, int burst) {
            this.id = id;
            this.burst = burst;
        }
    }

    static Node head, tail;

    static void addProcess(int id, int burst) {
        Node newNode = new Node(id, burst);

        if (head == null) {
            head = tail = newNode;
            tail.next = head;
        } else {
            tail.next = newNode;
            tail = newNode;
            tail.next = head;
        }
    }

    static void display() {
        if (head == null) {
            System.out.println("No processes.");
            return;
        }

        Node temp = head;

        do {
            System.out.print("P" + temp.id + "(" + temp.burst + ") ");
            temp = temp.next;
        } while (temp != head);

        System.out.println();
    }

    static void schedule(int quantum) {
        if (head == null || quantum <= 0) return;

        int time = 0;
        int totalWaiting = 0;
        int totalTurnaround = 0;
        int count = 0;

        Node temp = head;

        do {
            count++;
            temp = temp.next;
        } while (temp != head);

        int ids[] = new int[count];
        int burst[] = new int[count];
        int completion[] = new int[count];

        temp = head;

        for (int i = 0; i < count; i++) {
            ids[i] = temp.id;
            burst[i] = temp.burst;
            temp = temp.next;
        }

        int remaining[] = burst.clone();
        int completed = 0;

        while (completed < count) {
            for (int i = 0; i < count; i++) {
                if (remaining[i] > 0) {
                    int run = Math.min(quantum, remaining[i]);

                    time += run;
                    remaining[i] -= run;

                    if (remaining[i] == 0) {
                        completion[i] = time;
                        completed++;
                    }
                }
            }

            System.out.println("After Round:");
            for (int i = 0; i < count; i++) {
                if (remaining[i] > 0) {
                    System.out.print("P" + ids[i] + "(" + remaining[i] + ") ");
                }
            }
            System.out.println();
        }

        for (int i = 0; i < count; i++) {
            int turnaround = completion[i];
            int waiting = turnaround - burst[i];

            totalWaiting += waiting;
            totalTurnaround += turnaround;
        }

        System.out.println("Average Waiting Time: "
                + (double) totalWaiting / count);

        System.out.println("Average Turnaround Time: "
                + (double) totalTurnaround / count);

        head = tail = null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter burst time for P" + i + ": ");
            addProcess(i, sc.nextInt());
        }

        System.out.print("Enter time quantum: ");
        int quantum = sc.nextInt();

        System.out.println("Process Queue:");
        display();

        schedule(quantum);

        sc.close();
    }
}
