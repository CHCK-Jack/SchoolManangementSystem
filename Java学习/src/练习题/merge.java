package Á·Ï°Ìâ;
import java.util.*;
import java.util.List;
public class merge {

	public static int[][] merge(int[][] intervals) {
		if( intervals == null || intervals.length == 0) {
			return new int[0][0];
		}
		Arrays.sort(intervals);
		List<int[]> res = new ArrayList<>();
		res.add(intervals[0]);
		
		for(int i=1 ; i<intervals.length;i++) {
			int[] last=res.get(res.size()-1);
			int[] curr = intervals[i];
			if(curr[0]<=last[1]) {
				last[1] = Math.max(last[1], curr[1]);
				
			}else {
				res.add(curr);
			}
		}
		
		return res.toArray(new int[res.size()][]);
	}
	public static void main(String args[]) {
		int[][] intervals = {{1,3},{2,6},{8,10},{15,18}};
		int[][] interval = merge(intervals);
		for(int i=0;i<interval.length;i++) {
			for(int j=0;j<interval[i].length;j++) {
				System.out.print(interval[i][j]+",");
			}
			System.out.println();
		}
		
	}
}
