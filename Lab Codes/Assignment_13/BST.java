import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class BST {

    static class Node {
        int data;
        Node left, right;

        Node(int value) {
            this.data = value;
            this.left = null;
            this.right = null;
        }
    }

    public static Node insert(Node root, int value) {
        if (root == null) {
            return new Node(value);
        }

        if (value < root.data) {
            root.left = insert(root.left, value);
        } else {
            root.right = insert(root.right, value);
        }

        return root;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Node root = null;

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter value to insert: ");
            int value = sc.nextInt();
            root = insert(root, value);
        }

        Queue<Node> q = new LinkedList<>();
        if (root != null)
            q.add(root);

        while (!q.isEmpty()) {
            int n = q.size();
            for (int i = 0; i < n; i++) {
                Node curr = q.poll();
                System.out.print(curr.data + " ");
                if (curr.left != null)
                    q.add(curr.left);
                if (curr.right != null)
                    q.add(curr.right);
            }
            System.out.println();
        }

        sc.close();
    }
}
