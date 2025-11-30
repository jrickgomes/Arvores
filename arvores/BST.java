class BST {
    class Node {
        int value;
        Node left, right;
        Node(int v) { value = v; }
    }

    Node root;

    void insert(int value) {
        root = insertRec(root, value);
    }

    Node insertRec(Node r, int v) {
        if (r == null) return new Node(v);
        if (v < r.value) r.left = insertRec(r.left, v);
        else r.right = insertRec(r.right, v);
        return r;
    }

    void inorder() { inorderRec(root); }
    void inorderRec(Node r) {
        if (r == null) return;
        inorderRec(r.left);
        System.out.print(r.value + " ");
        inorderRec(r.right);
    }
}
