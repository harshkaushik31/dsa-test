import java.util.Stack;

public class infix_to_postfix {

    public static boolean isOperator(char ch) {
        return ch == '+' || ch == '-' || ch == '*' || ch == '/';
    }

    public static int precedence(char ch) {
        if (ch == '+' || ch == '-') return 1;
        if (ch == '*' || ch == '/') return 2;
        return 0;
    }

    public static void main(String[] args) {

        // if '(' push into stack
        // if operand push to postfix
        // if operator
        //   - if stack is empty push into stack
        //   - if stack is not empty
        //       - if top of the stack is '(' or ')' then --> push the operator directly to postfix 
        //       - if priority of operator > top of stack --> push operator into stack
        //       - if priority of operator < top of stack --> pop the opeator and push it to postfix --> go to step 1 
        // if operator is ')' pop and put into postfix till I get the '(' and remove the '(' from the stack
        // if stack is not empty pop all the opeator from stack and add to postfix

        Stack<Character> st = new Stack<>();
        StringBuilder postfix = new StringBuilder();

        // String infix = "a-(b*c-d)/e";
        String infix = "(a/(b-c+d))*(e-a)*c";

        for (char ch : infix.toCharArray()) {

            if (Character.isLetterOrDigit(ch)) {      
                postfix.append(ch);
            }
            else if (ch == '(') {                     
                st.push(ch);
            }
            else if (ch == ')') {                     
                while (!st.isEmpty() && st.peek() != '(') {
                    postfix.append(st.pop());
                }
                st.pop();
            }
            else if (isOperator(ch)) {                
                while (!st.isEmpty() && precedence(st.peek()) >= precedence(ch)) {
                    postfix.append(st.pop());
                }
                st.push(ch);
            }
        }

        while (!st.isEmpty()) {
            postfix.append(st.pop());
        }

        System.out.println("Postfix: " + postfix);
    }
}
