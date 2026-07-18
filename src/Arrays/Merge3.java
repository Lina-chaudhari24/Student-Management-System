package Arrays;

import java.util.Arrays;

public class Merge3 {
	public static void main(String[]args) {
		int [] a = {1,9,15,32,46,98,104};
		int [] b = {2,5,20,34,56,100};
		int [] c = {4,12,26,40,78,137,150};
		System.out.println(Arrays.toString(merge3(a,b,c)));
		
	}
	public static int[] merge3(int[] a,int[] b,int[] c)
	{
		int ans[] = new int[a.length + b.length + c.length];
		int i=0,j=0,l=0,k=0;
		while(i<a.length && j<b.length && l<c.length)
		{
			if(a[i]<=b[j] && a[i]<=c[l])
			{
				ans[k++] = a[i++];
			}
			else if(b[j]<=a[i] && b[j]<=c[l]) {
				ans[k++] = b[j++];
			}
			else {
				ans[k++] = c[l++];
			}
		}
		while(i<a.length) {
			ans[k++] = a[i++];
		}
		while(j<b.length) {
			ans[k++] = b[j++];
		}
		while(l<c.length) {
			ans[k++] = c[l++];
		}
		return ans;
	}
}
