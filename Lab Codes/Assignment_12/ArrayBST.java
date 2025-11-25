public class ArrayBST {
    private Integer[] tree;  
    private int size;       

    public ArrayBST(int size) {
        this.size = size;
        tree = new Integer[size];
    }
    
    public void insert(int value) {
        insertHelper(0, value);
    }

    private void insertHelper(int index, int value) {
        if (index >= size) {
            System.out.println("Cannot insert " + value + " (out of bounds)");
            return;
        }

        if (tree[index] == null) {
            tree[index] = value;
            return;
        }

        if (value < tree[index]) {
            insertHelper(2 * index + 1, value); 
        } else if (value > tree[index]) {
            insertHelper(2 * index + 2, value);
        } else {
            System.out.println("Duplicate value " + value + " not inserted");
        }
    }
    
    public void inorder() {
        System.out.print("Inorder Traversal: ");
        inorderHelper(0);
        System.out.println();
    }

    private void inorderHelper(int index) {
        if (index >= size || tree[index] == null)
            return;

        inorderHelper(2 * index + 1);
        System.out.print(tree[index] + " ");
        inorderHelper(2 * index + 2);
    }

   
    public void printArray() {
        System.out.print("Array Representation: ");
        for (Integer val : tree) {
            System.out.print((val != null ? val : "_") + " ");
        }
        System.out.println();
    }

 
    public static void main(String[] args) {
        ArrayBST bst = new ArrayBST(15);

        bst.insert(50);
        bst.insert(30);
        bst.insert(70);
        bst.insert(20);
        bst.insert(40);
        bst.insert(60);
        bst.insert(80);

        bst.inorder();
        bst.printArray();

    }
}
