import java.util.Scanner;

public class LL_final {
    
    static class Node {
        private int data;
        private Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Insertion at end
    public static Node insertAtEnd(Node head) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the value for the new node: ");
        int value = sc.nextInt();
        Node temp = new Node(value);

        Node curr = head;

        if (head == null) {
            head = temp;
            return head;
        }

        while(curr.next != null){
            curr = curr.next;
        }

        
        curr.next = temp;

        return head;
    }

    // Insert at start
    public static Node insertAtStart(Node head) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the value for the new node: ");
        int value = sc.nextInt();
        Node temp = new Node(value);

        if (head == null) {
            head = temp;
        } else {
            temp.next = head;
            head = temp;
        }

        return head;
    }

    // Insertion at specific posn
    public static Node insertAtSpecific(Node head, int pos) {
        Scanner sc = new Scanner(System.in);

        if (pos < 0) {
            System.out.println("Invalid position");
            return head;
        }

        Node curr = head;
        for (int i = 0; i < pos - 1; i++) {
            if (curr == null) {
                System.out.println("Position out of bounds");
                return head;
            }
            curr = curr.next;
        }

        System.out.println("Enter the value for the new node: ");
        int value = sc.nextInt();
        Node temp = new Node(value);

        if (curr == null) {
            System.out.println("Position out of bounds");
            return head;
        }

        temp.next = curr.next;
        curr.next = temp;

        return head;
    }

    // delete from begining
    public static Node deleteStart(Node head){
        
        if(head == null){
            return null;
        }

        head = head.next;

        return head;
    }

    // delete from the end
    public static Node deleteEnd(Node head){

        Node curr = head;

        if(head == null){
            return null;
        }

        while(curr.next.next != null){
            curr = curr.next;
        }

        curr.next = null;

        return head;
    }

    // Deletion at specific posn
    public static Node deleteAtSpecific(Node head, int pos) {
        Scanner sc = new Scanner(System.in);

        if (pos < 0) {
            System.out.println("Invalid position");
            return head;
        }

        Node curr = head;
        for (int i = 0; i < pos - 1; i++) {
            if (curr == null) {
                System.out.println("Position out of bounds");
                return head;
            }
            curr = curr.next;
        }

        

        if (curr == null || curr.next == null) {
            System.out.println("Position out of bounds");
            return head;
        }

        curr.next = curr.next.next;

        return head;
    }


    // Print the linked list
    public static void printLL(Node head) {
        Node curr = head;

        if (curr == null) {
            System.out.println("List is empty.");
            return;
        }

        while (curr != null) {
            System.out.print(curr.data + " -> ");
            curr = curr.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Node head = null;

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Insert at the beginning");
            System.out.println("2. Insert at the end");
            System.out.println("3. Insert at a specific position");
            System.out.println("4. Display linked list");
            System.out.println("5. Delete from start");
            System.out.println("6. Delete from End");
            System.out.println("7. Delete at a specific positon");
            System.out.println("8. Delete at a specific positon");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    head = insertAtStart(head);
                    break;
                case 2:
                    head = insertAtEnd(head);
                    break;
                case 3:
                    System.out.print("Enter the position to insert: ");
                    int pos = sc.nextInt();
                    head = insertAtSpecific(head, pos);
                    break;
                case 4:
                    printLL(head);
                    break;
                case 5:
                    head = deleteStart(head);
                    break;
                case 6:
                    head = deleteEnd(head);
                    break;
                case 7:
                    System.out.print("Enter the position to delete: ");
                    int posn = sc.nextInt();
                    head = deleteAtSpecific(head, posn);
                    break;
                case 8:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
}
