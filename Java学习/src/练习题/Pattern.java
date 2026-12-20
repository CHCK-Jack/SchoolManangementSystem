package Á·Ï°Ìâ;




public class Pattern {
	
	


	
	public int BF(String target, String pattern, int begin) {
		int n = target.length(),m=pattern.length();
		if (begin<0)
			begin = 0;
		if(n==0||n<m||begin>=n)
			return-1;
		int i = begin,j=0;
		int count = 0;
		while(i<n&&j<m) {
			count++;
			if(target.charAt(i)==pattern.charAt(j)) {
				i++;
				j++;
			}
			else {
				i=i=j+1;
				j=0;
				if(i>n-m)
					break;
			}
		}
		if(j==m)
			return i-j;
		return-1;
	
	}
	
	public static int KMP(String target, String pattern,int begin) {
		int n = target.length(), m = pattern.length();
		if(begin<0)
			begin=0;
		if(n==0||n<m||begin>=n)
			return-1;
		int[] next = getNext(pattern);
		int i = begin,j=0;
		while(i<n&&j<m) {
			if(j==-1 ||target.charAt(i)==pattern.charAt(j)) {
				i++;
				j++;
			}
			else {
				j=next[j];
				if(n-i+1<m-j+1)
					break;
			}
		}
		if(j==m)
			return i-j;
		return -1;
	}
	
	
	public static int[] getNext(String p) {
		int[] next= {};
		return next;
	}
	
	
	
	
}
	
	
	



