import java.util.Scanner;

public class Bin_Tree_using_ll{
    static class Node{
        int data;
        Node left;
        Node right;
        public Node(){
            this.data = -1;
            this.left = null;
            this.right = null;
        }
        public Node(int value){
            this.data = value;
        }
    }
    public static Node insert(Node root, Scanner sc) {
        System.out.print("Enter the value for the node (-1 for no node): ");
        int value = sc.nextInt();

        if (value == -1) return null;

        root = new Node(value);

        System.out.println("Enter left child of " + value);
        root.left = insert(root.left, sc);

        System.out.println("Enter right child of " + value);
        root.right = insert(root.right, sc);

        return root;
    }
    public static void inorder(Node root){
        if(root == null) return;
        inorder(root.left);
        System.out.print(root.data+" ");
        inorder(root.right);
    }
    public static void preorder(Node root){
        if(root == null) return;
        System.out.print(root.data+" ");
        preorder(root.left);
        preorder(root.right);
    }
    public  static void postorder(Node root){
        if(root == null) return;
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data+" ");
    }
    public static void main(String[] args){
        Node root = new Node();
        // root.data = 12;
        // root.left = new Node(23);
        // root.right = new Node(24);
        // root.left.left = new Node(15);
        // root.left.right = new Node(34);
        // root.right.left = new Node(89);
        // root.right.right = new Node(69);
        Scanner sc = new Scanner(System.in);
        root = insert(root,sc);
        postorder(root);
        System.out.println();
    }
}