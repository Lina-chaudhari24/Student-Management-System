import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class ProductDataExtractor {

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		try {
			FileWriter fw = new FileWriter("products.csv");
			
			fw.write("ProductName,Price,Rating \n");
			
			System.out.print("How many products do you want to enter? : ");
			int n = sc.nextInt();
			sc.nextLine();
			
			for(int i=1; i<=n; i++)
			{
				System.out.println("\nEnter Details of product " + i);
				
				System.out.print("Enter Product Name : ");
				String name = sc.nextLine();
				
				System.out.print("Enter Product Price : ");
				double price = sc.nextDouble();
				
				System.out.print("Enter Product Rating : ");
				double rating = sc.nextDouble();
				
				sc.nextLine();
				
				fw.write(name + "," + price + "," +rating + "\n");	
			}
			fw.close();
			System.out.print("\n Product data saved into products.csv file successfully! ");
			}
		catch(IOException e)
		{
			System.out.println("Error : " + e.getMessage());
			
		}
		sc.close();
	}

}
