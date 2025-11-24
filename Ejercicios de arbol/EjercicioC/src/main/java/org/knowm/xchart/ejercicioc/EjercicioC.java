package org.knowm.xchart.ejercicioc;

class CharNode {
    char key;
    CharNode left, right;

    CharNode(char item) {
        key = item;
        left = right = null;
    }
}

class CharBST {
    CharNode root;

    CharBST() {
        root = null;
    }

    void insert(char key) {
        root = insertRec(root, key);
    }

    CharNode insertRec(CharNode root, char key) {
        if (root == null) {
            root = new CharNode(key);
            return root;
        }
        if (key < root.key)
            root.left = insertRec(root.left, key);
        else if (key > root.key)
            root.right = insertRec(root.right, key);
        return root;
    }

    boolean search(char key) {
        System.out.print("Recorrido búsqueda (" + key + "): ");
        return searchRec(root, key);
    }

    boolean searchRec(CharNode root, char key) {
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

    void insertMultiple(char[] keys) {
        for (char k : keys) insert(k);
    }

    void searchMultiple(char[] keys) {
        for (char k : keys) {
            boolean found = search(k);
            System.out.println(found ? " - Encontrado" : " - No encontrado");
        }
    }

    // ---------------------------------------------------------
    //  MÉTODO ASCII PARA MOSTRAR EL ÁRBOL
    // ---------------------------------------------------------
    void printAsciiTree() {
        System.out.println("\nÁRBOL BST (ASCII):\n");
        printAsciiRec(root, "", true);
        System.out.println();
    }

    void printAsciiRec(CharNode node, String prefix, boolean isTail) {
        if (node == null) return;

        System.out.println(prefix + (isTail ? "└── " : "├── ") + node.key);

        // hijos
        if (node.left != null || node.right != null) {
            if (node.left != null && node.right != null) {
                printAsciiRec(node.left, prefix + (isTail ? "    " : "│   "), false);
                printAsciiRec(node.right, prefix + (isTail ? "    " : "│   "), true);
            } else if (node.left != null) {
                printAsciiRec(node.left, prefix + (isTail ? "    " : "│   "), true);
            } else {
                printAsciiRec(node.right, prefix + (isTail ? "    " : "│   "), true);
            }
        }
    }

    // ---------------------------------------------------------

    void inorder() {
        inorderRec(root);
        System.out.println();
    }

    void inorderRec(CharNode root) {
        if (root != null) {
            inorderRec(root.left);
            System.out.print(root.key + " ");
            inorderRec(root.right);
        }
    }
}

public class EjercicioC {

    public static void main(String[] args) {

        CharBST bstC = new CharBST();
        char[] keysC = {'A', 'Y', 'E', 'F', 'G', 'X', 'W', 'U', 'Z', 'R', 'B'};
        bstC.insertMultiple(keysC);

        // Búsquedas en C
        char[] searchC = {'U', 'V', 'W'};
        bstC.searchMultiple(searchC);

        // Adiciones a C
        char[] addC = {'L', 'M', 'N', 'O'};
        bstC.insertMultiple(addC);

        System.out.print("\nÁrbol C (inorden): ");
        bstC.inorder();

        // Mostrar árbol en ASCII
        bstC.printAsciiTree();
    }
}
