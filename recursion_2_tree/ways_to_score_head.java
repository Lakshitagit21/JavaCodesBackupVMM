/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recursion_2_tree;

/**
 *
 * @author lakshitasodhi
 */
public class ways_to_score_head {
     public static void main(String[] args) {
        
       
        System.out.println(ways(13));
       
    }
    static int ways(int target){
        if(target==0){
            return 1;
        }
        else if(target<0){
            return 0;
        }
        else{
            
               return(ways(target-1)+ways(target-3)+ways(target-5));
        }
    }
    
}
