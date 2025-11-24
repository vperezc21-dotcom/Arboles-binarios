
package org.knowm.xchart.ejerciciob;

class Node {
    int key;
    Node left, right;

    Node(int item) {
        key = item;
        left = right = null;
    }
}

class BST {
    Node root;

    BST() {
        root = null;
    }

    void insert(int key) {
        root = insertRec(root, key);
    }

    Node insertRec(Node root, int key) {
        if (root == null) {
            root = new Node(key);
            return root;
        }
        if (key < root.key)
            root.left = insertRec(root.left, key);
        else if (key > root.key)
            root.right = insertRec(root.right, key);
        return root;
    }

    boolean search(int key) {
        System.out.print("Recorrido búsqueda (" + key + "): ");
        return searchRec(root, key);
    }

    boolean searchRec(Node root, int key) {
        if (root == null)
            return false;
        System.out.print(root.key + " ");
        if (key == root.key)
            return true;
        if (key < root.key)
            return searchRec(root.left, key);
        else
            return searchRec(root.right, key);
    }

    void inorder() {
        inorderRec(root);
        System.out.println();
    }

    void inorderRec(Node root) {
        if (root != null) {
            inorderRec(root.left);
            System.out.print(root.key + " ");
            inorderRec(root.right);
        }
    }
}

public class EjercicioB {

    public static void main(String[] args) {

        BST bstB = new BST();
        int[] keysB = {32, 67, 43, 25, 52, 56, 78, 64, 23, 67};
        for (int k : keysB) bstB.insert(k);

        // Búsquedas en B
        int[] searchKeysB = {23, 24, 25};
        for (int k : searchKeysB) {
            boolean found = bstB.search(k);
            System.out.println(found ? " - Encontrado" : " - No encontrado");
        }

        // Adición de claves a B: {24, 26, 27}
        int[] addB = {24, 26, 27};
        for (int k : addB) bstB.insert(k);

        // Mostrar árbol B en orden
        System.out.print("Árbol B (inorden): ");
        bstB.inorder();
    }
}
