public class ArrayBinaryTree{
    private String[] tree;
    private int lastUsedIndex;

    public ArrayBinaryTree(int size){
        tree = new String[size + 1];
        lastUsedIndex = 0;
    }
    
    public void insert(String value){
        if(lastUsedIndex >= tree.length - 1){
            System.out.println("Cannot insert element, because tree is full");
        }
        lastUsedIndex++;
        tree[lastUsedIndex] = value;
    }

    public void inorderTraversal(int index){
        if(index > lastUsedIndex || tree[index] == null){
            return;
        }
        inorderTraversal(2*index);
        System.out.print(tree[index]+" ");
        inorderTraversal(2*index + 1);
    }

    public void preorderTraversal(int index){
        if(index > lastUsedIndex || tree[index] == null){
            return;
        }
        System.out.print(tree[index]+" ");
        preorderTraversal(2*index);
        preorderTraversal(2*index + 1);
    }

    public void postorderTraversal(int index){
        if(index > lastUsedIndex || tree[index] == null){
            return;
        }
        postorderTraversal(2*index);
        postorderTraversal(2*index + 1);
        System.out.print(tree[index] +" ");
    }

    public static void main(String[] args) {
        ArrayBinaryTree myTree = new ArrayBinaryTree(10);
        myTree.insert("A");
        myTree.insert("B");
        myTree.insert("C");
        myTree.insert("D");
        myTree.insert("E");
        myTree.insert("F");

        System.out.println("Inorder Traversal");
        myTree.postorderTraversal(1);
        System.out.println();
    }
}