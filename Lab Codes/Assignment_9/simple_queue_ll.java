import java.util.Scanner;

public class simple_queue_ll {
    static class Node{
        int data;
        Node next;
        Node(){
            this.data = 0;
            this.next = null;
        }
    }

    public static Node enqueue(Node head, Scanner sc){
        int value = sc.nextInt();
        Node newNode = new Node();
        newNode.data = value;

        if(head == null) return newNode;

        newNode.next = head;
        head = newNode;

        return head;
    }

    public static Node dequeue(Node head){
        if(head.next == null) return null;

        Node curr = head;
        while(curr.next.next != null){
            curr = curr.next;
        }
        curr.next = null;
        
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
            System.out.println("1. Enquequ");
            System.out.println("2. Dequeue");
            System.out.println("3. Display");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    head = enqueue(head, sc);
                    break;
                case 2:
                    head = dequeue(head);
                    break;
                case 3:
                    display(head);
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
