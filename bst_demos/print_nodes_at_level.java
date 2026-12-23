package bst_demos;

public class print_nodes_at_level {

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
        print(bst.root,3,0);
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
