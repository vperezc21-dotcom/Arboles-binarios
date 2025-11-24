
package org.knowm.xchart.ejercicioa;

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

    void deleteKey(int key) {
        root = deleteRec(root, key);
    }

    Node deleteRec(Node root, int key) {
        if (root == null)
            return root;

        if (key < root.key)
            root.left = deleteRec(root.left, key);
        else if (key > root.key)
            root.right = deleteRec(root.right, key);
        else {
            if (root.left == null)
                return root.right;
            if (root.right == null)
                return root.left;

            root.key = minValue(root.right);
            root.right = deleteRec(root.right, root.key);
        }
        return root;
    }

    int minValue(Node root) {
        int minv = root.key;
        while (root.left != null) {
            root = root.left;
            minv = root.key;
        }
        return minv;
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

public class EjercicioA {

    public static void main(String[] args) {

        BST bstA = new BST();
        int[] keysA = {10, 43, 24, -10, 54, 0, 23, 82, 43};
        for (int k : keysA) bstA.insert(k);

        // Búsquedas en A
        int[] searchKeysA = {22, 0, 24, 23};
        for (int k : searchKeysA) {
            boolean found = bstA.search(k);
            System.out.println(found ? " - Encontrado" : " - No encontrado");
        }

        // Adiciones a A: {-5, -3, 22, 44}
        int[] addA = {-5, -3, 22, 44};
        for (int k : addA) bstA.insert(k);

        // Eliminaciones en A: {10, 54, 82}
        int[] delA = {10, 54, 82};
        for (int k : delA) bstA.deleteKey(k);

        System.out.print("Árbol A (inorden): ");
        bstA.inorder();
    }
}
