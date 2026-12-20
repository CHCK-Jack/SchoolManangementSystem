package ¡∑œ∞Ã‚;

public class lengthLongestSubstring {

	public  static int lengthLongestSubstring(String s) {
		if (s==null || s.length()==0) {
			return 0;
		}
		
		int[] charIndex = new int[128];
		for(int i=0;i<128;i++) {
			charIndex[i] = -1;
		}
		
		int maxlen = 0;
		int left = 0;
		for (int right=0;right<s.length();right++) {
			char currentChar = s.charAt(right);
			
			if (charIndex[currentChar]>=left) {
				left = charIndex[currentChar]+1;
				
			}
			charIndex[currentChar] = right;
			maxlen = Math.max(maxlen, right-left+1);
		}
		return maxlen;
	}
	public static void main(String[] args) {
		System.out.println(lengthLongestSubstring("pwwkew"));
	}
}
