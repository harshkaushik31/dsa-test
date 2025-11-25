import java.util.Scanner;

public class circular_queue_ll {
    static class Node {
        int data;
        Node next;

        Node() {
            this.data = 0;
            this.next = null;
        }

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    
    public static Node enqueue(Node head, Node tail, Scanner sc) {
        int value = sc.nextInt();
        Node newNode = new Node(value);

        if (head == null) {
            head = newNode;
            tail = newNode;
            tail.next = head;  
        } else {
            tail.next = newNode;
            tail = newNode;
            tail.next = head;
        }
        return tail;
    }

    public static Node dequeue(Node head, Node tail) {
        if (head == null) {
            System.out.println("Queue is empty!");
            return head; 
        }

        if (head == tail) {
            head = null; 
            tail = null;
        } else {
            head = head.next; 
            tail.next = head;
        }

        return head;
    }

    public static void display(Node head, Node tail) {
        if (head == null) {
            System.out.println("Queue is empty.");
            return;
        }

        Node curr = head;
        while (curr != tail) {
            System.out.print(curr.data + " -> ");
            curr = curr.next;
        }
        System.out.println(curr.data); 
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Node head = null; 
        Node tail = null;  

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Enqueue");
            System.out.println("2. Dequeue");
            System.out.println("3. Display");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value to enqueue: ");
                    tail = enqueue(head, tail, sc); 
                    if (head == null) head = tail; 
                    break;
                case 2:
                    head = dequeue(head, tail); 
                    if (head == null) tail = null; 
                    break;
                case 3:
                    display(head, tail); 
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
