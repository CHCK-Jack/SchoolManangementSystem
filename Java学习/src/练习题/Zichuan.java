package ¡∑œ∞Ã‚;

public class Zichuan {

	public static int Zichuan(String s) {
		int maxLength =0;
		int left = 0;
		int[] lastOccur = new int [128];
		for (int i =0;i<128;i++) {
			lastOccur[i]=-1;
		}
		for (int right=0; right <s.length();right++) {
			char current = s.charAt(right);
			if(lastOccur[current] >= left) {
				left = lastOccur[current]+1;
			}
			lastOccur[current] = right;
			maxLength = Math.max(maxLength, right-left+1);
		}
		return maxLength;
	}
	public static void main(String args[]) {
		System.out.print(Zichuan("abcabcd"));
	}
}
