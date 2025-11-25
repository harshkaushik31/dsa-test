import java.util.Scanner;

public class stack_ll {
    
    static class Node {
        private int data;
        private Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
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

    
    // delete from begining
    public static Node deleteStart(Node head){
        
        if(head == null){
            return null;
        }

        head = head.next;

        return head;
    }


    // Print the linked list
    public static void printLL(Node head) {
        Node curr = head;

        if (curr == null) {
            System.out.println("Stack is empty.");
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
            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Display");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    head = insertAtStart(head);
                    break;
                case 3:
                    printLL(head);
                    break;
                case 2:
                    head = deleteStart(head);
                    break;
                case 4:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
}
