
package bst_demos;

import java.util.ArrayList;


public class Kth_smallest_element {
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
        System.out.println(smallest(bst.root,3));
    }
    static int smallest(TNode t,int k){
        ArrayList<Integer>al= new ArrayList<>();
        inorder(t,al);
        return al.get(k-1);
    } 
    static void inorder(TNode t, ArrayList<Integer> al){
        if(t==null){
            
        }
        else{
        inorder(t.left,al);
        al.add(t.val);
        inorder(t.right,al);
    }
    }
}
