import java.util.Scanner;

public class Sort_DLL {
    static class Node {
        private int data;
        private Node next;
        private Node prev;

        public Node(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    
    public static void bubbleSort(Node head) {
        if (head == null || head.next == null) {
            return; 
        }

        boolean swapped;
        do {
            swapped = false;
            Node curr = head;

            while (curr != null && curr.next != null) {
                if (curr.data > curr.next.data) {
                    
                    int temp = curr.data;
                    curr.data = curr.next.data;
                    curr.next.data = temp;
                    swapped = true;
                }
                curr = curr.next;
            }
        } while (swapped); 
    }

    
    public static void printDLL(Node head) {
        Node curr = head;
        if (curr == null) {
            System.out.println("List is empty.");
            return;
        }

        while (curr != null) {
            System.out.print(curr.data + " <-> ");
            curr = curr.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        Node head = null;
        Node tail = null;

        Scanner sc = new Scanner(System.in);

        boolean cont = true;
        int number = 0;

        while (cont) {
            System.out.println("Enter the value: ");
            int value = sc.nextInt();

            Node temp = new Node(value);

            if (head == null) {
                head = temp;
                tail = temp;
            } else {
                tail.next = temp;
                temp.prev = tail;
                tail = temp;
            }

            number++;

            System.out.println("Do you want to continue? (y/n)");
            String yesOrNo = sc.next();

            if (yesOrNo.equals("n")) {
                cont = false;
            }
        }

        
        System.out.println("\nUnsorted Linked List:");
        printDLL(head);

        bubbleSort(head);

        System.out.println("\nSorted Linked List:");
        printDLL(head);

        System.out.println("Number of elements are: " + number);

        sc.close();
    }
}
