package Á·Ï°Ìâ;

import java.util.Arrays;

public class Sumofthreenumber {

	public static int[] Sumofthreenumber(int[] arr,int target) {
		int[] res= new int[3];
		Arrays.sort(arr);
		if(arr.length<=3)
			return arr;
		int closestsum=arr[0]+arr[1]+arr[arr.length-1];
		int currentsum=0;
		for(int i=0;i<arr.length-2;i++) {
			int left = i+1;
			int right = arr.length-1;
			while(left<right) {
				currentsum = arr[i]+arr[left]+arr[right];
				if(Math.abs(currentsum-target)<Math.abs(closestsum-target)) {
					closestsum=current;
					res[0] = arr[i];res[1]=arr[left];res[2]=arr[right];
					System.out.println(res[0]+" "+res[1]+" "+res[2]);
				}
				if(currentsum<target)
					left= left+1;
				else if(currentsum>target)
					right = right-1;
				else {
					res[0]= arr[i];res[1]=arr[left];res[2]=arr[right];
					return res;
				}
			}
		}
		return res;
	}
	public static void main(String args[]) {
		System.out.print(Sumofthreenumber([123],6));
	}
}
