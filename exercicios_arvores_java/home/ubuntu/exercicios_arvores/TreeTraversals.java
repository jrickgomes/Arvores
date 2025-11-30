import java.util.ArrayList;
import java.util.List;

public class TreeTraversals {

    static class Node {
        int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
            left = null;
            right = null;
        }
    }

    public static void preOrderTraversal(Node node, List<Integer> result) {
        if (node != null) {
            result.add(node.value);
            preOrderTraversal(node.left, result);
            preOrderTraversal(node.right, result);
        }
    }

    public static void inOrderTraversal(Node node, List<Integer> result) {
        if (node != null) {
            inOrderTraversal(node.left, result);
            result.add(node.value);
            inOrderTraversal(node.right, result);
        }
    }

    public static void postOrderTraversal(Node node, List<Integer> result) {
        if (node != null) {
            postOrderTraversal(node.left, result);
            postOrderTraversal(node.right, result);
            result.add(node.value);
        }
    }

    public static void main(String[] args) {
        // Construção da Árvore
        Node root = new Node(2);
        root.left = new Node(7);
        root.left.left = new Node(2);
        root.left.right = new Node(6);
        root.left.right.left = new Node(5);
        root.left.right.right = new Node(11);
        root.right = new Node(5);
        root.right.left = new Node(9);
        root.right.left.left = new Node(4);

        // Cálculo dos Percursos
        List<Integer> preOrder = new ArrayList<>();
        preOrderTraversal(root, preOrder);

        List<Integer> inOrder = new ArrayList<>();
        inOrderTraversal(root, inOrder);

        List<Integer> postOrder = new ArrayList<>();
        postOrderTraversal(root, postOrder);

        // Respostas dos Exercícios
        // Ex 02 (Pré-Ordem): 1º elemento
        int ex02PreOrder = preOrder.get(0);

        // Ex 04 (Pré-Ordem): Soma do 6º e 7º elemento
        int ex04PreOrderSum = preOrder.get(5) + preOrder.get(6);

        // Ex 01 (Em-Ordem): 3º elemento
        int ex01InOrder = inOrder.get(2);

        // Ex 02 (Pós-Ordem): 5º elemento
        int ex02PostOrder = postOrder.get(4);

        // Impressão dos Resultados
        System.out.println("Percurso Pré-Ordem: " + preOrder);
        System.out.println("Percurso Em-Ordem: " + inOrder);
        System.out.println("Percurso Pós-Ordem: " + postOrder);
        System.out.println("------------------------------");
        System.out.println("Exercício 02 (Pré-Ordem): 1º elemento = " + ex02PreOrder);
        System.out.println("Exercício 04 (Pré-Ordem): Soma do 6º (" + preOrder.get(5) + ") e 7º (" + preOrder.get(6) + ") elemento = " + ex04PreOrderSum);
        System.out.println("Exercício 01 (Em-Ordem): 3º elemento = " + ex01InOrder);
        System.out.println("Exercício 02 (Pós-Ordem): 5º elemento = " + ex02PostOrder);
    }
}
