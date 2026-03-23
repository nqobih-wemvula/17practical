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
        int n = 4; // Example: 2^4 - 1 = 15 elements
        int limit = (int) Math.pow(2, n) - 1;

        System.out.println("Building balanced BST with elements 1 to " + limit + "...");
        tree.buildBalanced(1, limit);

        System.out.println("Is it a valid BST? " + tree.isBST());

        System.out.print("In-order Traversal: ");
        tree.printInOrder(tree.getRoot());
    }
}




