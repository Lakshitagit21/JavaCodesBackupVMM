package bst_demos;

public class BinarySearchTree {

    TNode root;

    void add(int val) {
        TNode t = root;
        //first node
        if (isEmpty()) {
            TNode nd = new TNode(val);
            root = nd;
            System.out.println(val +" added as first node");
        } else {
            while (true) {
                if (val == t.val) {
                    //do nothing
                    System.out.println("duplicate" +val);
                    break;
                } else if (val < t.val) {
                    //add as left
                    if (t.left == null) {
                        TNode nd = new TNode(val);
                        t.left = nd;
                        System.out.println(val+ " added as left node of "+ t.val);
                        break;
                    } else {
                        t = t.left;
                    }

                }else if(val>t.val){
                    if(t.right==null){
                        TNode nd= new TNode(val);
                        t.right=nd;
                        System.out.println(val+ " added as right node of "+t.val);
                        break;
                    }
                    else{
                        t=t.right;
                    }
                }

            }
        }

    }

    boolean isEmpty() {
        if (root == null) {
            return true;
        } else {
            return false;
        }
    }
    //return root==null ;
    
    void inorder(TNode t){
        if(t==null){
            return;
        }
        else{
            inorder(t.left);
            System.out.print(t.val+" ");
            inorder(t.right);
        }
//        if(t!=null){
//            inorder(t.left);
//            System.out.print(t.val+" ");
//            inorder(t.right);
//        }
    }
    
     void preorder(TNode t){
        if(t==null){
        }
        else{
             System.out.print(t.val+" ");
            preorder(t.left);
           
            preorder(t.right);
        }
     }
      void postorder(TNode t){
        if(t==null){
        }
        else{
             
            postorder(t.left);
           
           postorder(t.right);
            System.out.print(t.val+" ");
        }
     }
      int size(){
          int count[]={0};
          docounting(root,count);
          return count[0];
      }
      void docounting(TNode t,int count[]){
          if(t==null){
              //do nothing
          }
          else{
              count[0]++;
                docounting(t.left, count);
                docounting( t.right, count);
          }
      }
      //Head size
      
      int size(TNode t){
          if(t==null){
              return 0;
          }
          else{
          return 1+size(t.left)+size(t.right);
      }
      }
     
}
