import java.util.Scanner;

public class Final_DLL {

    static class Node{
        int data;
        Node next;
        Node prev;
        Node(){
            this.data = 0;
            this.next = null;
            this.prev = null;
        }
    }

    // Insertion at end
    public static Node insertAtEnd(Node head){
        Scanner sc = new Scanner(System.in);
        int value = sc.nextInt();

        Node temp = new Node();
        temp.data = value;

        if(head == null){
            head = temp;
            return head;
        }

        Node curr = head;
        while(curr.next != null){
            curr = curr.next;
        }

        curr.next = temp;
        temp.prev = curr;

        return head;
    }

    // Insertion at begining
    public static Node insertAtBegining(Node head){
        Scanner sc = new Scanner(System.in);

        int value = sc.nextInt();
        Node temp = new Node();

        temp.data = value;

        if(head == null){
            head = temp;
            return head;
        }

        temp.next = head;
        head.prev = temp;
        head = temp;

        return head;

    }

    // Insertion at any pos
    public static Node insertAtPos(Node head, int pos){
        Scanner sc = new Scanner(System.in);

        int value = sc.nextInt();
        Node temp = new Node();
        temp.data = value;

        if(pos < 0){
            System.out.println("Enter correct pos: ");
            return head;
        }

        Node curr = head;
        for(int i = 0;i<pos - 1;i++){
            if(curr == null){
                System.out.println("Index out of bound");
                return head;
            }

            curr = curr.next;
        }

        temp.next = curr.next;
        curr.next.prev = temp;
        temp.prev = curr;
        curr.next = temp;

        return head;
    }

    // Printing in the DLL
    public static void printDLL(Node head){
        Node curr = head;

        if(curr == null){
            System.out.println("The DLL is empty");
        }

        while(curr != null){
            System.out.print(curr.data+ " <-> ");
            curr = curr.next;
        }

        System.out.println("null");
    } 

    // Deleting from Starting
    public static Node deleteFromStart(Node head){
        if(head == null){
            System.out.println("Empty DLL");
            return head;
        }

        if(head.next == null){
            return null;
        }

        head = head.next;
        head.prev = null;

        return head;

    }

    // Delete from Ending
    public static Node deleteFromEnd(Node head){
        if(head == null){
            System.out.println("Empty LL");
            return head;
        }

        if(head.next == null){
            return null;
        }

        Node curr = head;
        while(curr.next.next != null){
            curr = curr.next;
        }

        curr.next.prev = null;
        curr.next = null;

        return head;

    }

    // deletion at any pos
    public static Node deleteAtPos(Node head, int pos){
        if(pos < 0){
            System.out.println("Enter correct pos: ");
            return head;
        }

        Node curr = head;
        for(int i = 0;i<pos - 1;i++){
            if(curr == null){
                System.out.println("Index out of bound");
                return head;
            }

            curr = curr.next;
        }

        curr.next.next.prev = curr;
        curr.next = curr.next.next;

        return head;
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
            System.out.println("8. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    head = insertAtBegining(head);
                    break;
                case 2:
                    head = insertAtEnd(head);
                    break;
                case 3:
                    System.out.print("Enter the position to insert: ");
                    int pos = sc.nextInt();
                    head = insertAtPos(head, pos);
                    break;
                case 4:
                    printDLL(head);
                    break;
                case 5:
                    head = deleteFromStart(head);
                    break;
                case 6:
                    head = deleteFromEnd(head);
                    break;
                case 7:
                    System.out.print("Enter the position to delete: ");
                    int posn = sc.nextInt();
                    head = deleteAtPos(head, posn);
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
