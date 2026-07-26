//package Temp;
//import java.util.*;
//
//class Node {
//  public int numberOfNodes ;
//  public char val ; 
//  public ArrayList<Node> next = new ArrayList<>();
//  public void method() {
//  }
//}
//
//class Tree {
//  public Node root = null;
//
//  
//  public void insert (String str , Node root){
//      Node current  = root ;
//      
//      if(current == null) {
//    	  root  = new Node() ;
//    	  root.val = str.charAt(0); 
//      }
//      
//      for(int i =0 ; i <  str.length() ; i++ ){
//          char temp  = str.charAt(i) ;
//          if (current.val == temp ) {
//        	  
//          }
//      }
//  }
//  
//}
//
//public class shortestUniquePreffix {
//
//	
//	public static ArrayList<String> findPrefixes(String[] arr) {
//        // code here
//		ArrayList<String> list = new ArrayList<>();
//		for(String i : arr) {
//			list.add(i);
//		}
//		list.sort((s1, s2) -> s1.compareTo(s2));
//		ArrayList<String> ans = new ArrayList<>();
//		for(int i = 0 ;i <list.size() -1 ;i++) {
//			String str  = list.get(i);
//			String str2 = list.get(i+1);
//			for(int j = 0 ;j<str.length() ; j++) {
//				String temp = str.substring(0,j+1);
//				temp =  "^" + temp + ".*";
//				String temp2  = "^" + 
//				if(str2.matches(temp)) {
//					continue;
//				}
//				ans.add(temp.substring(1,temp.length()-2));
//				break;
//			}
//		}
//		String str2  = ans.get(ans.size()-1);
//		String str = list.get(list.size()-1);
//		for(int j = 0 ;j<str.length() ; j++) {
//			String temp = str.substring(0,j+1);
//			temp =  "^" + temp + ".*";
//			if(str2.matches(temp)) {
//				continue;
//			}
//			ans.add(temp.substring(1,temp.length()-2));
//			break;
//		}
//		return ans; 
//    }
//	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//		int n = sc.nextInt();
//		
//		String[] arr  = new String[n];
//		for(int i = 0 ;i<n;i++) {
//			arr[i] = sc.next();
//		}
//		
//		ArrayList<String> ans = findPrefixes(arr) ;
//		
//		for( String i : ans) {
//			System.out.println(i);
//		}
//	}
//
//}
