
package bst_demos;

public class Conatins_element {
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
        System.out.println(conatins(bst.root, 27));
    }
    static boolean conatins(TNode root, int val){
        boolean found =false;
        TNode t=root;
        while(true){
            if(t==null){
                break;
            }
            else if(t.val==val){
                found =true;
                break;
            }
            else if(val<t.val){
                t=t.left;
            }
            else if(val>t.val){
                t=t.right;
            }
        }
        return found;
    }
    
    }
    

