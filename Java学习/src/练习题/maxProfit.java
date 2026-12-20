package 练习题;

public class maxProfit {
	//贪心算法		时间复杂度为O(n) n表示时间复杂度		空间复杂度为T(1)
	public static int maxProfit(int[] prices) {
		int maxprofit=0;	//总利润
		//从第二天开始判断是否比前一天高
		for (int i = 1; i<prices.length;i++) {
			//比昨天高就加上
			if (prices[i]>prices[i-1]) {
				maxprofit+=prices[i]-prices[i-1];
			}
		}
		return maxprofit;
	}
	//动态规划法	时间复杂度为O(1)	空间复杂度为T(n)
	public static int maxProfit2(int[] prices) {
		if(prices==null || prices.length==0) {
			return 0;
		}
		int n=prices.length;
		int[][] dp=new int[n][2];
		dp[0][0] = 0;
		dp[0][1] = -prices[0];
		for(int i=1; i<n;i++) {
			dp[i][0] = Math.max(dp[i-1][0], dp[i-1][1]+prices[i]);
			dp[i][1] = Math.max(dp[i-1][1], dp[i-1][0]-prices[i]);
			
		}
		return dp[n-1][0];
	}
	public static int maxProfit3(int[] prices) {
		if(prices==null || prices.length==0) {
			return 0;
		}
		int n=prices.length;
		int[][]dp =new int[n][5];
		dp[0][0] = 0;
		dp[0][1] = -prices[0];
		dp[0][2] = 0;
		dp[0][3] = -prices[0];
		for(int i=1;i<n;i++) {
			dp[i][0] = dp[i-1][0];
			dp[i][1] = Math.max(dp[i-1][1], dp[i-1][0]-prices[i]);
			dp[i][2] = Math.max(dp[i-1][2], dp[i-1][1]+prices[i]);
			dp[i][3] = Math.max(dp[i-1][3], dp[i-1][2]-prices[i]);
			dp[i][4] = Math.max(dp[i-1][4], dp[i-1][3]+prices[i]);
		}
		return Math.max(dp[n-1][0], Math.max(dp[n-1][2], dp[n-1][4]));
	}
	public static void main(String args[]) {
		int[] price = {7,1,5,3,4,6};
		System.out.println(maxProfit3(price));
	}

}
