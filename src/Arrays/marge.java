package Arrays;

import java.util.Arrays;

public class marge {
	public static void main(String[]args) {
		int [] a = {1,9,15,32,46,98,104,150};
		int [] b = {2,5,20,34,56,100};
		System.out.println(Arrays.toString(merge(a,b)));
	}

	public static int [] merge(int [] a,int [] b) {
		int ans []= new int [a.length + b.length];
		int i=0 ,j=0 ,k=0;
		while(i<a.length && j<b.length)
		{
			if(a[i]<=b[j]) {
				ans[k++] = a[i++];
			}
			else if(a[i] > b[j]) {
				ans[k++] = b[j++];
			}
		}
		while(i<a.length)
		{
			ans[k++] = a[i++];
		}
		while(j < b.length)
		{
			ans[k++] = b[j++];
		}
		return ans;
		
	}

}
