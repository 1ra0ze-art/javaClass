
public class IntigerManupulation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//   math
		// A rectangle with width of 12,length of 15;
		// cylinder,and a cone
		// the volume of a cylinder is power(r,2),PI*h
		// the volume of a cone volume of a cylinder/3
		// our cylinder and cone has a radius of 8 and the height of 14,calculate the volume of a cylinder
		int a=5,b=6;
		int radius  = 4;
		int p=49;
		int height = 14;
		int r=8;
		double areaofacircle =Math.pow(radius, 2)* Math.PI;
		double cylindervolume = Math.PI * Math.pow(r, 2) * height;
		double conevolume = (Math.PI * Math.pow(r, 2) *height)/3;
		System.out.println("the maximumn betwee "+a+" and "+b+" is  "+Math.max(a, b)+"\n");
		System.out.println("the minimum betwee "+a+" and "+b+" is  "+Math.min(a, b)+"\n");
		System.out.println("the area of circle is equal to "+areaofacircle+ "\n");
		System.out.println("the squareroot of "+p+ "is: "+Math.sqrt(p));
		System.out.println("the volume of the cylinder is :" + cylindervolume);
		System.out.println("the volume of the cone  is :" + conevolume);	
	}

}