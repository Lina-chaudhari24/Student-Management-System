import java.util.Random;
import java.util.Scanner;

public class GuessNumber 
{
	public static void main(String [] args)
	{
		Random r = new Random();
		Scanner sc = new Scanner(System.in);
		
		int randomNumber = r.nextInt(100) + 1;
		
		int guess;
		System.out.println("Guess Number Between 1 to 100");
		
		do
		{
		System.out.print("Enter Your Guess : ");
		guess = sc.nextInt();
		
		if(guess > randomNumber)
		{
			System.out.println("Too High!");
		}
		else if(guess < randomNumber)
		{
			System.out.println("Too Low!");
		}
		else
		{
			System.out.println("Correct Number!");
		}
		}
		while(guess != randomNumber);
	}
}





