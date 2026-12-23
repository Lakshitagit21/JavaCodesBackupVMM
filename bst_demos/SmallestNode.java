
package bst_demos;


public class SmallestNode {
    public static void main(String[] args) {
          BinarySearchTree bst=new BinarySearchTree();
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
        System.out.println(smallest(bst.root));
         System.out.println(smallestRec(bst.root));
        
    }
  static  int smallest(TNode t){
        while(t.left!=null){
            t=t.left;
        }
        return t.val;
    }
  static int smallestRec(TNode t){
      if(t.left==null){
          return t.val;
      }
      else{
          return smallestRec(t.left);
      }
  }
    
}
