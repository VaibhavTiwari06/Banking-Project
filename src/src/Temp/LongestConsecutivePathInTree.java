package Temp;
class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        left = null;
        right = null;
    }
}

class Solution {
    
    public int lc(Node root, int prev, int count){
        if(root.left == null && root.right == null){
            return 0;
        }
        else{
            if(root.data - 1 == prev ) count += 1;
            else count = 0 ; 
            int lmax = root.left != null ? lc(root.left, root.data, count) : 0 ; 
            int rmax = root.right != null ? lc(root.right, root.data, count) : 0 ;
            return count > lmax ? count > rmax ? count : rmax : lmax > rmax ? lmax : rmax ;
        }
    }
    
    public int longestConsecutive(Node root) {
        return lc(root,-1,0);
    }
}
public class LongestConsecutivePathInTree {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	}

}
