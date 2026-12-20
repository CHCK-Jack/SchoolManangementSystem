package ¡∑œ∞Ã‚;

public class miniPathsum {

	public static int miniPathsum(int[][] grid) {
		if(grid == null || grid.length == 0 || grid[0].length==0) {
			return 0;
		}
		int m= grid.length;
		int n= grid[0].length;
		for(int j=1;j<n;j++) {
			grid[0][j]+=grid[0][j-1];
		}
		for(int j=1;j<n;j++) {
			grid[j][0]+=grid[j-1][0];
		}
		for(int i=1;i<m;i++) {
			for(int j=1;j<n;j++) {
				grid[i][j]+=Math.min(grid[i-1][j], grid[i][j-1]);
			}
		}
		return grid[m-1][n-1];
	}
	int[][] grid= {{1,3,1},{1,5,1},{4,2,1}}	;
	
	
	
	
	public static void main(String args[]) {
		int[][] grid= {{1,3,1},{1,5,1},{4,2,1}}	;
		System.out.print(miniPathsum(grid));
	}
}
