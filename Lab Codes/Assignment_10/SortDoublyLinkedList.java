import java.util.Scanner;

public class SortDoublyLinkedList {

    class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
        
        Node(){
            this.data = 0;
            this.prev = null;
            this.next = null;
        }
    }

    private Node head;

    public void insert(Scanner sc) {
        System.out.println("Enter the value: ");
        int data = sc.nextInt();
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
        newNode.prev = temp;
    }

    public void printList() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public void insertionSort(){
        if(head == null || head.next == null){
            return;
        }

        Node curr = head.next;
        while(curr != null){
            Node next = curr.next;
            Node temp = curr.prev;
            while(temp != null && temp.data > curr.data){
                temp = temp.prev;
            }

            if(temp != curr.prev){
                if(curr.next != null){
                    curr.next.prev = curr.prev;
                }
                if(curr.prev != null){
                    curr.prev.next = curr.next;
                }
                curr.prev = temp;
                if(temp != null){
                    curr.next = temp.next;
                    if(temp.next != null){
                        temp.next.prev = curr;
                    }
                    temp.next = curr;
                }else{
                    curr.next = head;
                    head.prev = curr;
                    head = curr;
                }
            }
            curr = next;
        }
    }
    
    public static void main(String[] args) {
        SortDoublyLinkedList list = new SortDoublyLinkedList();

        Scanner sc = new Scanner(System.in);
        boolean cont = true;

        while(cont){
            System.out.println("Do you want to continue(1/0): ");
            cont = sc.nextBoolean();

            list.insert(sc);

        }

        System.out.println("Orignal: ");
        list.printList();

        list.insertionSort();

        System.out.println("Sorted: ");
        list.printList();
    }
}
