package ¡∑œ∞Ã‚;

public class Jumpinggame {

	public static boolean Jumpinggame(int[] nums) {
		int maxreach = 0;
		int n = nums.length;
		for(int i=0;i<n;i++) {
			if(i>maxreach) {
				return false;
			}
			maxreach = Math.max(maxreach,i+nums[i]);
			
			if(maxreach > n-1) {
				return true;
			}
		}
		return maxreach >= n-1;
	}

	
	
	public static void main(String[] args) {
		int[] nums = {2,3,1,1,4};
		System.out.println(Jumpinggame(nums));

	}

}
