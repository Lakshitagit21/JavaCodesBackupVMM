
package bst_demos;


public class print_only_left_of_tree {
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
        inorder(bst.root.left);
    }
   static void inorder(TNode t){
        if(t==null){
            return;
        }
        else{
            inorder(t.left);
            System.out.print(t.val+" ");
            inorder(t.right);
        }
//       
    }
    
}
