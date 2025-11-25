import java.util.Stack;

public class StackSorter {

    // Function to sort the stack
    public static void sortStack(Stack<Integer> stack) {
        Stack<Integer> sortedStack = new Stack<>();

        // Pop elements from the original stack and insert them in sorted order into sortedStack
        while (!stack.isEmpty()) {
            // Pop the top element from the stack
            int temp = stack.pop();

            // While the sortedStack is not empty and the top element of sortedStack is greater than temp
            while (!sortedStack.isEmpty() && sortedStack.peek() > temp) {
                stack.push(sortedStack.pop());  // Push the top element of sortedStack back to the original stack
            }

            // Push the temp element to sortedStack
            sortedStack.push(temp);
        }

        // Copy elements back from sortedStack to the original stack (if needed)
        while (!sortedStack.isEmpty()) {
            stack.push(sortedStack.pop());
        }
    }

    // Main function to test the sorting
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();

        // Pushing elements into the stack
        stack.push(4);
        stack.push(3);
        stack.push(10);
        stack.push(1);
        stack.push(7);

        System.out.println("Original Stack: " + stack);

        // Sorting the stack
        sortStack(stack);

        System.out.println("Sorted Stack: " + stack);
    }
}
