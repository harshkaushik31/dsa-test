import java.util.Scanner;

public class circular {

    static class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Insert at beginning
    public static Node insertionAtBegin(Node head, Scanner sc) {
        System.out.print("Enter value: ");
        int value = sc.nextInt();
        Node temp = new Node(value);

        if (head == null) {
            temp.next = temp;
            return temp;
        }

        Node curr = head;
        while (curr.next != head) {
            curr = curr.next;
        }

        curr.next = temp;
        temp.next = head;
        head = temp;

        return head;
    }

    // Insert at end
    public static Node insertionAtEnd(Node head, Scanner sc) {
        System.out.print("Enter value: ");
        int value = sc.nextInt();
        Node temp = new Node(value);

        if (head == null) {
            temp.next = temp;
            return temp;
        }

        Node curr = head;
        while (curr.next != head) {
            curr = curr.next;
        }

        curr.next = temp;
        temp.next = head;

        return head;
    }

    // Delete at beginning
    public static Node deletionAtBeginning(Node head) {
        if (head == null) {
            System.out.println("List is empty.");
            return null;
        }
        if (head.next == head) {
            return null;
        }

        Node curr = head;
        while (curr.next != head) {
            curr = curr.next;
        }
        curr.next = head.next;
        head = head.next;

        return head;
    }

    // Delete at end
    public static Node deletionAtEnd(Node head) {
        if (head == null) {
            System.out.println("List is empty.");
            return null;
        }
        if (head.next == head) {
            return null;
        }

        Node curr = head;
        while (curr.next.next != head) {
            curr = curr.next;
        }
        curr.next = head;

        return head;
    }

    // Display circular linked list
    public static void display(Node head) {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        Node curr = head;
        do {
            System.out.print(curr.data + " -> ");
            curr = curr.next;
        } while (curr != head);
        System.out.println("(back to head)");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Node head = null;

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Insert at the beginning");
            System.out.println("2. Insert at the end");
            System.out.println("3. Delete from start");
            System.out.println("4. Delete from end");
            System.out.println("5. Display linked list");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    head = insertionAtBegin(head, sc);
                    break;
                case 2:
                    head = insertionAtEnd(head, sc);
                    break;
                case 3:
                    head = deletionAtBeginning(head);
                    break;
                case 4:
                    head = deletionAtEnd(head);
                    break;
                case 5:
                    display(head);
                    break;
                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
}
