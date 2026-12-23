package bst_demos;

public class Range_in_BST {

    public static void main(String[] args) {

        BinarySearchTree bst = new BinarySearchTree();
        bst.add(50);
        bst.add(40);
        bst.add(30);
        bst.add(10);
        bst.add(20);
        bst.add(65);
        bst.add(60);
        bst.add(75);
        bst.add(80);
        bst.add(70);
        bst.add(15);
        bst.add(25);
        bst.add(85);
        bst.add(90);
        bst.add(100);
        int sum[] = {0};
        range(bst.root, 20, 40, sum);
        System.out.println(sum[0]);
    }

    static void range(TNode t, int min, int max, int sum[]) {
        if (t == null) {

        } else {
            range(t.left, min, max, sum);
            if (t.val >= min && t.val <= max) {
                System.out.println(t.val + " ");
                sum[0] += t.val;
            }
            range(t.right, min, max, sum);
        }
    }
}
