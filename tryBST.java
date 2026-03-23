public class BST {
    private Node root;

    public BST() {
        this.root = null;
    }

    // Standard Insert Procedure
    public void insert(int data) {
        root = insertRecursive(root, data);
    }

    private Node insertRecursive(Node root, int data) {
        if (root == null) {
            return new Node(data);
        }
        if (data < root.data) {
            root.left = insertRecursive(root.left, data);
        } else if (data > root.data) {
            root.right = insertRecursive(root.right, data);
        }
        return root;
    }

    // Predicate to check if the tree is a valid BST
   
