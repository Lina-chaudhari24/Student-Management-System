package myfirstproject;

public class developer {
	int id;
	String name;
	double salary;

	public developer(int i,String n,double s) {
		// TODO Autoi-generated constructor stub
		id=i;
		name=n;
		salary=s;
		
	}
public void display()
{
	System.out.println("id :"+id);
	System.out.println("name :" +name);
	System.out.println("salary:"+salary);
	System.out.println("-----------");
	
}
public void code()
{
	System.out.println("developer is running");
}
public class developerdriver
{
	public static void main(String [] args)
	{
		developer d=new developer(101,"lina",50000);
		d.code();
		d.display();
	}
	}
}

