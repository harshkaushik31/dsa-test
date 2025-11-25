import java.util.ArrayList;
import java.util.Scanner;

public class queue_dequeue {

    public static void insertRear(ArrayList<Integer> arr){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the value: ");
        int value = sc.nextInt();

        arr.addLast(value);
    }

    public static void removeFront(ArrayList<Integer> arr){
        arr.removeFirst();
    }

    public static void insertStart(ArrayList<Integer> arr){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the value: ");
        int value = sc.nextInt();
        arr.addFirst(value);
    }

    public static void removeRear(ArrayList<Integer> arr){
        arr.removeLast();
    }

    public static void display(ArrayList<Integer> arr){
        System.out.println(arr);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> queue = new ArrayList<>();

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Insert Front");
            System.out.println("2. Insert Rear");
            System.out.println("3. Remove Front");
            System.out.println("4. Remove Rear");
            System.out.println("5. Display");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    insertStart(queue);
                    break;
                case 2:
                    insertRear(queue);
                    break;
                case 3:
                    removeFront(queue);
                    break;
                case 4:
                    removeRear(queue);
                    break;
                case 5:
                    display(queue);
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
}
