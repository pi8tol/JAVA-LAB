
import java.util.Scanner;

class Both_Direction {

    static class Node {
        int data;
        Node next;
        Node prev;

        Node(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

        for (int i = 0; i < n; i++) {

            int value = sc.nextInt();
            Node newNode = new Node(value);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                newNode.prev = tail;
                tail.next = newNode;
                tail = newNode;
            }
        }

        int x = sc.nextInt();
        int p = sc.nextInt();

        Node current = head;

        for (int i = 0; i < p; i++) {
            current = current.next;
        }

        Node newNode = new Node(x);

        newNode.prev = current;
        newNode.next = current.next;

        if (current.next != null) {
            current.next.prev = newNode;
        } else {
            tail = newNode;
        }

        current.next = newNode;

        current = head;

        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }

        System.out.println();

        current = tail;

        while (current != null) {
            System.out.print(current.data + " ");
            current = current.prev;
        }

        System.out.println();

        sc.close();
    }
}

