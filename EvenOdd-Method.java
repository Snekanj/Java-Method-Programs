import java.util.*;
public class EvenOdd
{
	public void even_odd(int n)
	{
		if(n % 2 == 0)
		{
		 System.out.println(n + " it is Even number");
		}
		else
		{
		 System.out.println(n + " it is Odd number");
		}
	}
public static void main(String args[])
{
 Scanner sc = new Scanner(System.in);
 System.out.println("Enter a Number : ");
 int n = sc.nextInt();
 EvenOdd obj = new EvenOdd();
 obj.even_odd(n);
}
}