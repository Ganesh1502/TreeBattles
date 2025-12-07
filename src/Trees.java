import java.util.Arrays;
import java.util.TreeSet;

class Node {
    int value;
    Node right;
    Node left;

    Node(int value) {
        this.value = value;
    }
}

public class Trees {

    private Node root;

    public void insertTree(int num) {
        Node newNode = new Node(num);

        if (root == null) {
            root = newNode;
            return;
        }

        Node node = root;
        Node parent = null;

        while (node != null) {
            parent = node;

            if (num < node.value) {
                node = node.left;
            } else if (num > node.value) {
                node = node.right;
            } else {
                return;
            }
        }

        if (num < parent.value) {
            parent.left = newNode;
        } else {
            parent.right = newNode;
        }
    }

    public void populateBalance(int[] arr) {
        Arrays.sort(arr);
        TreeSet<Integer> set = new TreeSet<>();
        for (int n : arr) {
            set.add(n);
        }
        int[] uniqueArray = set.stream().mapToInt(Integer::intValue).toArray();
        root = populateBalanced(uniqueArray, 0, uniqueArray.length - 1);

    }

    public Node populateBalanced(int[] arr, int lo, int hi) {

        if (lo > hi) {
            return null;
        }
        int mid = lo + (hi - lo) / 2;
        Node node = new Node(arr[mid]);
        node.left = populateBalanced(arr, lo, mid - 1);
        node.right = populateBalanced(arr, mid + 1, hi);
        return node;
    }

    public void display() {
        displayPreOrder(root);
    }

    private void displayPreOrder(Node node) {
        if (node == null) {
            return;
        }
        System.out.println(node.value);
        displayPreOrder(node.left);
        displayPreOrder(node.right);
    }

    public int height(Node node) {
        if (node == null) {
            return 0;
        }
        int left = height(node.left);
        int right = height(node.right);
        return Math.max(left, right) + 1;
    }

    private boolean isBalanced(Node node) {
        if (node == null) {
            return true;
        }
        int left = height(node.left);
        int right = height(node.right);

        if (Math.abs(left - right) > 1) {
            return false;
        }
        return isBalanced(node.left) && isBalanced(node.right);
    }

}
