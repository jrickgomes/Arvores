class AVL {
    class Node {
        int value, height;
        Node left, right;
        Node(int v) { value = v; height = 1; }
    }

    Node root;

    int h(Node n) { return n == null ? 0 : n.height; }
    int bal(Node n) { return n == null ? 0 : h(n.left) - h(n.right); }

    Node rotR(Node y) {
        Node x = y.left;
        Node t = x.right;
        x.right = y;
        y.left = t;
        y.height = Math.max(h(y.left), h(y.right)) + 1;
        x.height = Math.max(h(x.left), h(x.right)) + 1;
        return x;
    }

    Node rotL(Node x) {
        Node y = x.right;
        Node t = y.left;
        y.left = x;
        x.right = t;
        x.height = Math.max(h(x.left), h(x.right)) + 1;
        y.height = Math.max(h(y.left), h(y.right)) + 1;
        return y;
    }

    Node insert(Node n, int v) {
        if (n == null) return new Node(v);
        if (v < n.value) n.left = insert(n.left, v);
        else n.right = insert(n.right, v);

        n.height = 1 + Math.max(h(n.left), h(n.right));
        int b = bal(n);

        if (b > 1 && v < n.left.value) return rotR(n);
        if (b < -1 && v > n.right.value) return rotL(n);
        if (b > 1 && v > n.left.value) {
            n.left = rotL(n.left);
            return rotR(n);
        }
        if (b < -1 && v < n.right.value) {
            n.right = rotR(n.right);
            return rotL(n);
        }
        return n;
    }

    void insert(int v) { root = insert(root, v); }
}
