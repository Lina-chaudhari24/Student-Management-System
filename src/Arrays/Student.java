package Arrays;

public class Student {
	
	String name;
	int roll;
	String coll;
	double per;
	String dept;
	int age;
	public Student() {
		
	}
	public Student(String name,int roll,String coll,double per,String dept,int age)
	{
		this.name = name;
		this.roll =roll;
		this.coll = coll;
		this.per = per;
		this.dept = dept;
		this.age = age;
	}
	
	@Override
	public String toString()
	{
		return "[name=" + name +",coll =" +coll + ",per="+per +
				", dept =" + dept + ",age="+ age + "]";
				
	}
}
