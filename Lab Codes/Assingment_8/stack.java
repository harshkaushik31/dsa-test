import java.util.Scanner;

public class stack {

    static int STACK_SIZE;

    public static int push(int [] stck,int top){
        if(top == STACK_SIZE - 1){
            System.out.println("Overflow");
        }

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value to put in stack: ");
        int value = sc.nextInt();

        top++;
        stck[top] = value;

        return top;
    }

    public static int pop(int [] stck, int top){
        if(top == -1){
            System.out.println("Underflow");
        }

        top--;

        return top;
    }

    public static void display(int [] stck, int top){
        for(int i = 0;i <= top;i++){
            System.out.print(stck[i]+" ");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements in the stack: ");
        STACK_SIZE= sc.nextInt();

        int top = -1;

        int stck [] = new int[STACK_SIZE];

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Display");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    top = push(stck, top);
                    break;
                case 2:
                    top = pop(stck, top);
                    break;
                case 3:
                    display(stck, top);
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }

    }
}
