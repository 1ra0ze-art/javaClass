\
public class Main {
	
	public static void main(String[]args) {
		String name = "Oz";
		int age = 25;
		int a = 2;
		int b = 5;
		int c ;
		int products,modulus,difference;
		
		products = a+b;
		modulus = a%b;
		difference = a-b;
		c=a+b;
		System.out.println("My name is " + name + "and my age is " + age + " years old " );
		System.out.println(" the sum of "+a+" "+ "+ "+b +"="+c+"\n");
		System.out.println("The difference between "+a+" and "+b+" is "+difference+"\n");
		System.out.println("The products of "+a+" and "+b+" is "+products+"\n");
		System.out.println("The modulus os "+a+" to "+b+" is "+modulus+"\n");
	}
}