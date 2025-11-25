import java.util.Scanner;

public class doubly_queue_ll {
    static class Node{
        int data;
        Node next;
        Node(){
            this.data = 0;
            this.next = null;
        }
    }
    public static Node enqueue_start(Node head, Scanner sc){
        int value = sc.nextInt();
        Node newNode = new Node();
        newNode.data = value;

        if(head == null) return newNode;

        newNode.next = head;
        head = newNode;

        return head;
    }

    public static Node enqueue_end(Node head, Scanner sc){
        int value = sc.nextInt();
        Node newNode = new Node();

        newNode.data = value;

        if(head == null) return newNode;

        Node curr = head;
        while(curr.next != null){
            curr = curr.next;
        }
        curr.next = newNode;

        return head;
    }

    public static Node dequeue_end(Node head){
        if(head.next == null) return null;

        Node curr = head;
        while(curr.next.next != null){
            curr = curr.next;
        }
        curr.next = null;
        
        return head;
    }

    public static Node dequeue_start(Node head){
        if(head.next == null) return null;

        head = head.next;
        
        return head;
    }

    public static void display(Node head){
        Node curr = head;
        while(curr != null){
            System.out.print(curr.data+" -> ");
            curr = curr.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Node head = null; 

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Enquequ start");
            System.out.println("2. enqueue end");
            System.out.println("3. dequeue start");
            System.out.println("4. dequeue end");
            System.out.println("5. Display");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    head = enqueue_start(head, sc);
                    break;
                case 2:
                    head = enqueue_end(head, sc);
                    break;
                case 3:
                    head = dequeue_start(head);
                    break;
                case 4:
                    head = dequeue_end(head);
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
