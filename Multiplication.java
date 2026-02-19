import java.util.*;
public class Multiplication
{
	public void mul(int n)
	{
	 
	 for(int i = 1; i <= 10; i++)
	 {
	  int result = n * i;
	  System.out.println(n + " x " + i + " = " + result);
	 }
	}
public static void main(String args[])
{
 Scanner sc = new Scanner(System.in);
 System.out.println("Enter a number : ");
 int n = sc.nextInt();
 Multiplication obj = new Multiplication();
 obj.mul(n);
}
}
	   