
public class StringManipulation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//equals(); returns a boolean
		//trim() to remove white spaces
		//I'm in class one;
		
		String txt1 = "We are class year 2 students in university";
		String txt2 = "We are class year 2 students in university";
		String txt3 = "            Hello           ";
		String txt4 = txt1.concat(txt3);
		String txt5 = "I\'m in class one";
		
		System.out.println("The location of the world students is located at "+txt1.indexOf("students")+"\n");
		System.out.println("The character on seventh position is: "+txt1.charAt(7)+"\n");
		System.out.println(txt1.equals(txt2)+"\n");
		System.out.println("The text before is: "+txt3+" and the text after is: "+txt3.trim());
		System.out.println("txt1 and txt3 concatinated they result to: "+txt4);
		System.out.println(txt1+txt3);
		System.out.println(txt5);

	}

}
