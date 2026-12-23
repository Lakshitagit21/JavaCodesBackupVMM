
package bst_demos;

//Breadth first search
public class level_order_traversal {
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
        levelOrderTraversal(bst.root);
    }
    static void levelOrderTraversal(TNode root){
        int h=height(root);
        for(int i=0;i<=h-1;i++){
            print(root,i,0);
        }
    }
     static int height(TNode t){
        if(t==null){
            return 0;
        }
        else{
            int left_height= 1+height(t.left);
                        int right_height= 1+height(t.right);
                        return Math.max(left_height,right_height);

        }
    }
     static void print(TNode t,int level,int i){
        if(t==null){
            
        }
        else if(i==level){
            System.out.print(t.val+" ");
        }
        else{
            if(i<level){
                print(t.left,level,i+1);
                print(t.right,level,i+1);
            }
        }
    }
    
    
}
