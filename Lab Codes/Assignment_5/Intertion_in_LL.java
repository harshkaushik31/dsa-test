import java.util.Scanner;

public class Intertion_in_LL {

    static class Node {
        private int data;
        private Node next;

        public Node() {
            this.data = 0;
            this.next = null;
        }
    }

    public static void main(String[] args) {
        Node head = null;
        Node tail = null;

        Scanner sc = new Scanner(System.in);

        boolean cont = true;
        int number = 0;

        while(cont){
            System.out.println("Enter the value: ");
            number++;
            int value = sc.nextInt();

            if(value == -1){
                break;
            }

            Node temp = new Node();
            temp.data = value;

            if(head == null){
                head = temp;
                tail = temp;
            }else{
                tail.next = temp;
                tail = temp;
            }

            System.out.println("Do you want to continue? (y/n)");

            String yesOrNo = sc.next();

            if(yesOrNo.equals("n")){
                cont = false;
            }

        }

        Node curr = new Node();
        curr = head;
        while(curr != null){
            System.out.print(curr.data+" -> ");
            curr = curr.next;
        }

        System.out.println("null");

        System.out.println("Number of elements are: "+number);

        System.out.println("Enter the value to search: ");

        int searchItem = sc.nextInt();

        int idx = 0;
        boolean found = false;
        curr = head;

        while(curr != null){
            idx++;
            if(curr.data == searchItem){
                System.out.println("Found the item at pos "+idx);
                found = true;
                break;
            }
            curr = curr.next;
        }

        if(!found){
            System.out.println("The Element does not exits");
        }

        sc.close();
    }
}
