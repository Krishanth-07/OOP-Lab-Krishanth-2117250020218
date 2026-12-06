import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

class Node<T> {
    T data;
    Node<T> left, right;

    Node(T data) {
        this.data = data;
    }
}

class BinaryTree<T> {
    Node<T> root;

    void preorder(Node<T> node) {
        if (node == null) return;
        System.out.print(node.data + " ");
        preorder(node.left);
        preorder(node.right);
    }

    void inorder(Node<T> node) {
        if (node == null) return;
        inorder(node.left);
        System.out.print(node.data + " ");
        inorder(node.right);
    }

    void postorder(Node<T> node) {
        if (node == null) return;
        postorder(node.left);
        postorder(node.right);
        System.out.print(node.data + " ");
    }

    void bfs() {
        if (root == null) return;
        Queue<Node<T>> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            Node<T> current = queue.poll();
            System.out.print(current.data + " ");
            if (current.left != null) queue.add(current.left);
            if (current.right != null) queue.add(current.right);
        }
    }

    void printAll() {
        if (root == null) {
            System.out.println("Tree is empty");
            return;
        }
        System.out.print("Preorder = ");
        preorder(root);
        System.out.print("\nInorder = ");
        inorder(root);
        System.out.print("\nPostorder = ");
        postorder(root);
        System.out.print("\nLevel Order = ");
        bfs();
        System.out.println();
    }
}

public class BinaryTreeDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter tree number (1-10): ");
        int choice = sc.nextInt();

        if (choice == 8) {
            BinaryTree<String> t = new BinaryTree<>();
            t.root = new Node<>("KRISH");
            t.root.left = new Node<>("CSE");
            t.root.right = new Node<>("D");
            t.printAll();
        } else if (choice == 9) {
            BinaryTree<Character> t = new BinaryTree<>();
            t.root = new Node<>('K');
            t.root.left = new Node<>('R');
            t.root.right = new Node<>('I');
            t.printAll();
        } else {
            BinaryTree<Integer> t = new BinaryTree<>();
            switch (choice) {
                case 1:
                case 2:
                    t.root = new Node<>(218);
                    t.root.left = new Node<>(21);
                    t.root.right = new Node<>(2117);
                    break;
                case 3:
                    t.root = new Node<>(218);
                    t.root.left = new Node<>(21);
                    t.root.left.left = new Node<>(2);
                    t.root.left.right = new Node<>(17);
                    t.root.right = new Node<>(2117);
                    break;
                case 4:
                    t.root = new Node<>(218);
                    break;
                case 5:
                    t.root = new Node<>(30);
                    t.root.left = new Node<>(20);
                    t.root.left.left = new Node<>(10);
                    break;
                case 6:
                    t.root = new Node<>(10);
                    t.root.right = new Node<>(20);
                    t.root.right.right = new Node<>(30);
                    break;
                case 7:
                    t.root = null;
                    break;
                default:
                    t.root = new Node<>(1);
                    t.root.left = new Node<>(2);
                    t.root.right = new Node<>(3);
                    t.root.left.left = new Node<>(4);
                    t.root.left.right = new Node<>(5);
                    t.root.right.left = new Node<>(6);
                    t.root.right.right = new Node<>(7);
            }
            t.printAll();
        }

        sc.close();

        // Name: Krishanth | REG NO: 2117250020218 | CSE D
        System.out.println("NAME: KRISHANTH");
        System.out.println("REG NO: 2117250020218");
    }
}
