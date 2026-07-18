package Arrays;

import java.util.Arrays;

public class StudentDB {
	
	static Student [] db = new Student[5];
	public static void main(String[]ages)
	{
		db[0] = new Student("Om",101,"Fc College",35,"CSE",21);
		db[1] = new Student("anurag",232,"JIT",45,"CSE",21);
		db[2] = new Student("Sakshi",433,"KIT",95,"Civil",22);
		db[3] = new Student("Divya",765,"MGM",85,"ENTC",23);
		db[4] = new Student("Neha",121,"DKT",70,"Mech",20);
		
		System.out.println(Arrays.toString(db));
		
		System.out.println(searchByName(db,"Nehal"));
		
		removeByRoll(db,433);
		
		System.out.println(Arrays.toString(db));
	}
	public static boolean removeByRoll(Student[]ar,int roll)
	{
		int index = searchByRoll(ar,roll);
		if(index!=-1)
		{
			Student[] temp = new Student[ar.length-1];
			for(int i=0; i<ar.length; i++) {
				if(i<index) {
					temp[i] = ar[i];
				}
				else if(i>index) {
					temp[i-1] = ar[i];
				}
			}
			db = temp;
			return true;
		}
		return false;
	}
	public static int searchByRoll(Student[]ar,int roll)
	{
		sortByRoll(ar);
		int start = 0, end=ar.length-1 ,mid=(start+end)/2;
		while(start <=end) {
			if(ar[mid].roll==roll) {
				return mid;
			}
			else if(roll>ar[mid].roll) {
				start = mid + 1;
			}
			else {
				end = mid-1;
			}
			mid =(start+end)/2;
		}
		return -1;
	}
	public static void sortByRoll(Student[]ar)
	{
		for(int i=0; i<ar.length-1;i++) {
			for(int j=0;j<ar.length-1-i;j++) {
				if(ar[j].roll>ar[j+1].roll) {
					Student temp = ar[j];
					ar[j] = ar[j+1];
					ar[j+1] = temp;
				}
			}
		}
	}
	public static boolean searchByName(Student[]ar,String name)
	{
		sortByName(ar);
		int start = 0,end=ar.length-1,mid=(start+end)/2;
		while(start<=end) {
			if(ar[mid].name.equals(name)){
				return true;
			}
			else if(ar[mid].name.compareToIgnoreCase(name)>0)
			{
				start =mid+1;
			}
			else {
				end = mid -1;
			}
			mid =(start+end)/2;
		}
		return false;
	}
	public static void sortByName(Student[]ar)
	{
		for(int i=0;i<ar.length-1;i++) {
			for(int j=0;j<ar.length-1-i;j++)
			{
				if((ar[j].name.compareToIgnoreCase(ar[j+1].name))>0)
				{
					Student temp = ar[j];
					ar[j] = ar[j+1];
					
					ar[j+1] = temp;
				}
			}
		}
	}
}
	
		
	
	
	
