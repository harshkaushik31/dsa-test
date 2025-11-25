import java.util.Scanner;
import java.util.ArrayList;

public class queue_fifo {

    public static void enqueue(ArrayList<Integer> arr){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the value: ");
        int value = sc.nextInt();

        arr.add(value);
    }

    public static void dequeue(ArrayList<Integer> arr){
        arr.remove(0);
    }

    public static void display(ArrayList<Integer> arr){
        System.out.println(arr);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> queue = new ArrayList<>();

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Enquque");
            System.out.println("2. Dequeue");
            System.out.println("3. Display");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    enqueue(queue);
                    break;
                case 2:
                    dequeue(queue);
                    break;
                case 3:
                    display(queue);
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
}
