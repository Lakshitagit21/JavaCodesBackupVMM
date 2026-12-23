
package bst_demos;


public class leetcode226_mirrorTree {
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
       mirror(bst.root);
    }
  static  void mirror(TNode t){
        if(t==null){
            return;
        }
        else{
             mirror(t.right);
            System.out.print(t.val+" ");
           
             mirror(t.left);
        }

    }
    
}
