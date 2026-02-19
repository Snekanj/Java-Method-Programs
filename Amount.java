import java.util.*;
public class Amount
{
	public int amount(int P, int R, int T)
	{
	 return (P*R*T)/100;
	}
public static void main(String args[])
{
 Scanner sc = new Scanner(System.in);
 System.out.println("Enter the Principal Amount : ");
 int P = sc.nextInt();
 System.out.println("Enter the Rate Of Interest : ");
 int R = sc.nextInt();
 System.out.println("Time Taken : ");
 int T = sc.nextInt();
 int SI = (P * R * T)/100;
 Amount obj = new Amount();
 obj.amount(P,R,T);
 System.out.println(SI);
}
}