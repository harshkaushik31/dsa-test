public class dll_sort {
    // Node class for doubly linked list
    class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    private Node head;  // Head of the list

    // Function to insert node at the end of the list
    public void insert(int data) {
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

    // Function to print the list
    public void printList() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    // Function to sort the list using Insertion Sort
    public void insertionSort() {
        if (head == null || head.next == null) {
            return;
        }

        Node current = head.next;
        while (current != null) {
            Node next = current.next;
            Node temp = current.prev;
            while (temp != null && temp.data > current.data) {
                temp = temp.prev;
            }

            if (temp != current.prev) {
                if (current.next != null) {
                    current.next.prev = current.prev;
                }
                if (current.prev != null) {
                    current.prev.next = current.next;
                }
                current.prev = temp;
                if (temp != null) {
                    current.next = temp.next;
                    if (temp.next != null) {
                        temp.next.prev = current;
                    }
                    temp.next = current;
                } else {
                    current.next = head;
                    head.prev = current;
                    head = current;
                }
            }
            current = next;
        }
    }

    public static void main(String[] args) {
        dll_sort list = new dll_sort();

        // Inserting elements into the list
        list.insert(4);
        list.insert(3);
        list.insert(10);
        list.insert(1);
        list.insert(7);

        System.out.println("Original List:");
        list.printList();

        // Sorting the list using Insertion Sort
        list.insertionSort();

        System.out.println("Sorted List:");
        list.printList();
    }
}
