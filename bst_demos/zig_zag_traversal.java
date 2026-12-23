
package bst_demos;

import java.util.*;


public class zig_zag_traversal {
    
    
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
        System.out.println(zigzag(bst.root));
        
    }
    
     public static List<List<Integer>> zigzag(TNode root) {
         int h=height(root);
         List<List<Integer> >main_list= new ArrayList<>();
         for(int i=0;i<=h-1;i++){
             List<Integer>al= new ArrayList<>();
             print(root,i,0,al);
             main_list.add(al);
         }
         return main_list;
         
        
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
     static void print(TNode t,int level,int i,List<Integer>al){
        if(t==null){
            
        }
        else if(i==level){
           if(i%2==0){
            al.add(t.val);}
           else{
               al.add(0,t.val);     //odd mei add first kardo
           }
        }
        else{
            if(i<level){
                print(t.left,level,i+1,al);
                print(t.right,level,i+1,al);
            }
        }
    }
}

