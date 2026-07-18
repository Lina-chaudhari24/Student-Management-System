package Arrays;

//public class merge2 {
//	public static void main(String agrs) {
//		int [] a= {500,408,300,295,240,210,195,170,145,111,99,68,21,18,7,4};
//		mergesort(a,0,a.length-1);
//		System.out.println(Arrays.toString(a));
//		}
//	public static void mergesort(int[] ar,int start,int mid) 
//	{
//		if(start<end) {
//		int mid =(start + end)\2;
//		mergesort(ar,start,mid);
//		mergesort(ar,mid+1,end);
//		mergesort(ar,start,mid,end);
//			}
//		}
//		public static void merge(int[] ar,int start,int mid,int end)
//		{
//			int ans[]= new int[ar.lenght];
//			int i=start,j=mid+1,k=start;
//			while(i<mid && j<=end)
//			{
//				if(ar[i]==a[j]) {
//					ans[k++]=ar[i++];
//				}
//				else if(ar[i] > ar[j])
//				{
//					ans[k++]=ar[i++];
//					
//				}
//			}
//			while(i<=mid) {
//				ans[k++]=ar[i++];
//			}
//			while(j<=end) {
//				ans[k++] = ar[j++];
//			}
//			for(int k2=start;k2<=end;k2++)
//			{
//				ar[k2]= ans[k2];
//			}
//		}
//
//}
