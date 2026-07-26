package Temp;

public class maximamRechableIndexValue {
    public static int maxIndexDifference(String s) {
        // code here
        int k = 0;
        int start = -1 ;
        int end = -1 ;
        for(int i = 0 ;i< s.length() ;i++){
            if(s.charAt(i) == 'a'){
                start = i;
                end = i ;
                k+=1;
                break ;
            }
        }
        if(start == -1) return start ;
        for(int i = start; i<s.length() ;i++){
            if((s.charAt(i) - 'a' ) <= k && s.charAt(i) != 'a'){
                end = i ;
                if((s.charAt(i) - 'a' ) == k)  k += 1 ;
                
            }
        }
        return end - start ;
    }

	public static void main(String ar[]) {
		
		String str = "ajbnrbcfdgvaf" ;
		System.out.println(maxIndexDifference(str));
	}
}
