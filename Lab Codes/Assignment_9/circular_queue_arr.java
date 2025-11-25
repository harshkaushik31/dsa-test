import java.util.Scanner;

public class circular_queue_arr {
    static int front;
    static int rear;
    static int MAX_CAPACITY;
    static int [] arr;

    public static boolean isFull(){
        if(arr.length == MAX_CAPACITY){
            return false;
        }
        return true;
    }

    public static boolean isEmpty(){
        if(front == -1 && rear == -1){
            return true;
        }
        return false;
    }

    public static void enqueue(int [] arr, Scanner sc){
        int value = sc.nextInt();

        if(isFull()){
            System.out.println("queue is full");
        }
        if(isEmpty()){
            front = 0;
            rear = 0;
            arr[0] = value;
        }else{
            rear = (rear+1)%MAX_CAPACITY;
            arr[rear] = value;
        }
    }

    public static void dequeue(int [] arr){
        if(isEmpty()){
            System.out.println("queue is already empty");
        }
        if(front == rear){
            System.out.println("empty");
            front = -1;
            rear = -1;
        }
        else{
            front = (front+1)%MAX_CAPACITY;
        }
    }

    public static void display(int [] arr){
        if(isEmpty()){
            System.out.println("already empty");
        }else{
            for (int i = front; i < rear+1; i++) {
                System.out.print(arr[i]+" ");
            }
        }
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        front = -1;
        rear = -1;

        System.out.println("Enter the capacity: ");
        MAX_CAPACITY = sc.nextInt();

        arr = new int[MAX_CAPACITY];

        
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
                    enqueue(arr, sc); 
                    break;
                case 2:
                    dequeue(arr); 
                    break;
                case 3:
                    display(arr); 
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
