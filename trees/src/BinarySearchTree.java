class Node1 {

        int key;
        Node1 left, right;

        public Node1(int item) {
            key = item;
            left = right = null;
        }
    }

    class BinarySearchTree {
        Node1 root;

        BinarySearchTree() {
            root = null;
        }

        void insert(int key) {
            root = insertRec(root, key);
        }

        Node1 insertRec(Node1 root, int key) {
            if (root == null) {
                return new Node1(key);
            }
            if (key < root.key) {
                root.left = insertRec(root.left, key);
            } else if (key > root.key) {
                root.right = insertRec(root.right, key);
            }
            return root;
        }

        void inorder() {
            inorderRec(root);
            System.out.println(); // For better formatting
        }

        void inorderRec(Node1 root) {
            if (root != null) {
                inorderRec(root.left);
                System.out.print(root.key + " ");
                inorderRec(root.right);
            }
        }

        void preorder() {
            preorderRec(root);
            System.out.println();
        }

        void preorderRec(Node1 root) {
            if (root != null) {
                System.out.print(root.key + " ");
                preorderRec(root.left);
                preorderRec(root.right);
            }
        }

        void postorder() {
            postorderRec(root);
            System.out.println();
        }

        void postorderRec(Node1 root) {
            if (root != null) {
                postorderRec(root.left);
                postorderRec(root.right);
                System.out.print(root.key + " ");
            }
        }

        boolean search(int key) {
            return searchRec(root, key) != null;
        }

        Node1 searchRec(Node1 root, int key) {
            if (root == null || root.key == key) {
                return root;
            }
            return (key < root.key) ? searchRec(root.left, key) : searchRec(root.right, key);
        }

        public static void main(String[] args) {
            BinarySearchTree tree = new BinarySearchTree();
            tree.insert(50);
            tree.insert(30);
            tree.insert(20);
            tree.insert(40);
            tree.insert(70);
            tree.insert(60);
            tree.insert(80);

            System.out.println("Inorder traversal:");
            tree.inorder();

            System.out.println("Preorder traversal:");
            tree.preorder();

            System.out.println("Postorder traversal:");
            tree.postorder();

            System.out.println("Search for 40: " + (tree.search(40) ? "Found" : "Not Found"));
            System.out.println("Search for 90: " + (tree.search(90) ? "Found" : "Not Found"));
        }
    }

