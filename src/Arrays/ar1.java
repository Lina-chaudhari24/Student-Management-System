package Arrays;

public class ar1 {
	public static void main(String[] args) {
		int a[]={1,2,3,4,5,6,7,8,9};
	    int last = a [a.length-1];
		for(int i= a.length-1; i>0;i--)
		{
			a[i]=a[i-1];
		}
		a[0]=last;
		System.out.println("Right rorated");
		
		for(int i=0;i<a.length;i++)
		{
			System.out.println(a[i]+ " ");
		}
		System.out.println();
		int first = a[0];
		for(int i=0;i<a.length-1;i++)
		{
			a[i]=a[i+1];
		}
		a[a.length-1]= first;
		System.out.println("left rorated");
		for(int i=0;i<a.length;i++)
		{
			System.out.println(a[i]+ " ");
		}
		
	}
		
}


	
	


