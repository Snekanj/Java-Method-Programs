import java.util.*;
public class Sum{
public int add(int a,int b)
{
	return a+b;
}
public static void main(String args[])
{
Scanner sc = new Scanner(System.in);
System.out.println("Enter the A value: ");
int a = sc.nextInt();
System.out.println("Enter the B value: ");
int b = sc.nextInt();
int c = a + b;
Sum obj = new Sum();
obj.add(a,b);
System.out.println("Addition Value of a and b is :" + c);
}
}