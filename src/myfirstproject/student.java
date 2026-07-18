package myfirstproject;

public class student {
	int rollnum;
	String name;
	String mobilenum;
	String address;

	public student(int r,String n,String m,String a) {
		// TODO Auto-generated constructor stub
		rollnum=r;
		name=n;
		mobilenum=m;
		address=a;
	}
    public void print() {
    	System.out.println(rollnum);
    	System.out.println(name);
    	System.out.println(mobilenum);
    	System.out.println(address);
    }
    public void read()
    {
    	System.out.println("student is reading");
    }
    public static void main(String [] args)
    
    {
    	student s1=new student(3,"ram","9375477356","deccan");
    			s1.print();  
    			s1.read();
    			student s2=new student(4,"lina","9375487356","deccan");
    			s2.print();  
    			s2.read();
    }  			
}

