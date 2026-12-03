package LinkedList.Assignment4;

import java.util.*;

public class SocialMediaFriends {

    static class Node {
        int id, age;
        String name;
        ArrayList<Integer> friends = new ArrayList<>();
        Node next;

        Node(int id, String name, int age) {
            this.id = id;
            this.name = name;
            this.age = age;
        }
    }

    static Node head;

    static void addUser(int id, String name, int age) {
        Node newNode = new Node(id, name, age);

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

    static Node findUser(int id) {
        Node temp = head;

        while (temp != null) {
            if (temp.id == id) return temp;
            temp = temp.next;
        }

        return null;
    }

    static void addFriend(int id1, int id2) {
        Node u1 = findUser(id1);
        Node u2 = findUser(id2);

        if (u1 != null && u2 != null && id1 != id2) {
            if (!u1.friends.contains(id2))
                u1.friends.add(id2);

            if (!u2.friends.contains(id1))
                u2.friends.add(id1);

            System.out.println("Friend connection added.");
        } else {
            System.out.println("Invalid users.");
        }
    }

    static void removeFriend(int id1, int id2) {
        Node u1 = findUser(id1);
        Node u2 = findUser(id2);

        if (u1 != null && u2 != null) {
            u1.friends.remove(Integer.valueOf(id2));
            u2.friends.remove(Integer.valueOf(id1));
            System.out.println("Friend removed.");
        }
    }

    static void displayFriends(int id) {
        Node user = findUser(id);

        if (user == null) {
            System.out.println("User not found.");
            return;
        }

        System.out.println("Friends of " + user.name + ": "
                + user.friends);
    }

    static void mutualFriends(int id1, int id2) {
        Node u1 = findUser(id1);
        Node u2 = findUser(id2);

        if (u1 == null || u2 == null) return;

        System.out.println("Mutual Friends:");

        for (int id : u1.friends) {
            if (u2.friends.contains(id)) {
                System.out.println(id);
            }
        }
    }

    static void search(String name) {
        Node temp = head;

        while (temp != null) {
            if (temp.name.equalsIgnoreCase(name)) {
                System.out.println(temp.id + " " + temp.name
                        + " " + temp.age);
                return;
            }
            temp = temp.next;
        }

        System.out.println("User not found.");
    }

    static void countFriends() {
        Node temp = head;

        while (temp != null) {
            System.out.println(temp.name + ": "
                    + temp.friends.size() + " friends");
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        addUser(1, "Aman", 20);
        addUser(2, "Riya", 19);
        addUser(3, "Rahul", 21);
        addUser(4, "Neha", 20);

        addFriend(1, 2);
        addFriend(1, 3);
        addFriend(2, 3);
        addFriend(2, 4);

        displayFriends(1);
        mutualFriends(1, 2);

        countFriends();

        System.out.print("Enter user name to search: ");
        search(sc.nextLine());

        sc.close();
    }
}
