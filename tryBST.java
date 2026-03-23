public class tryBST {
    static class Node {
        int data;
        Node left, right;

        public Node(int data) {
            this.data = data;
            this.left = this.right = null;
        }
    }
    static class BST {
        private Node root;

        public BST() {
            this.root = null;
        }

        public void insert(int key) {
            root = insertRecursive(root, key);
        }

        private Node insertRecursive(Node node, int key) {
            if (node == null) {
                return new Node(key);
            }
            if (key < node.data) {
                node.left = insertRecursive(node.left, key);
            } else if (key > node.data) {
                node.right = insertRecursive(node.right, key);
            }
            return node;
        }
        public void delete(int key) {
            root = deleteRecursive(root, key);
        }

        private Node deleteRecursive(Node root, int key) {
            if (root == null) return null;

            if (key < root.data) root.left = deleteRecursive(root.left, key);
            else if (key > root.data) root.right = deleteRecursive(root.right, key);
            else {
            
                if (root.left == null) return root.right;
                else if (root.right == null) return root.left;

                root.data = minValue(root.right);
                root.right = deleteRecursive(root.right, root.data);
            }
            return root;
        }

        private int minValue(Node root) {
            int minv = root.data;
            while (root.left != null) {
                minv = root.left.data;
                root = root.left;
            }
            return minv;
        }

        public boolean isBST() {
            return checkBST(root, Integer.MIN_VALUE, Integer.MAX_VALUE);
        }

        private boolean checkBST(Node node, int min, int max) {
            if (node == null) {
                return true;
            }

            if (node.data <= min || node.data >= max) {
                return false;
            }

            return checkBST(node.left, min, node.data) &&
                    checkBST(node.right, node.data, max);
        }

        public void buildBalanced(int start, int end) {
            if (start > end) return;

            int mid = start + (end - start) / 2;
            this.insert(mid);

            buildBalanced(start, mid - 1);
            buildBalanced(mid + 1, end);
        }


        public void printInOrder(Node node) {
            if (node == null) return;
            printInOrder(node.left);
            System.out.print(node.data + " ");
            printInOrder(node.right);
        }

        public Node getRoot() {
            return root;
        }
    }

    public static void main(String[] args) {
        BST tree = new BST();
        int n = 4; 
        int limit = (int) Math.pow(2, n) - 1;

        System.out.println("Building balanced BST with elements 1 to " + limit + "...");
        tree.buildBalanced(1, limit);

        System.out.println("Is it a valid BST? " + tree.isBST());

        System.out.print("In-order Traversal: ");
        tree.printInOrder(tree.getRoot());
    }
}




