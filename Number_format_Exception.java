package svpp3;

public class Number_format_Exception {
	public static void main(String[] args) {
		String value="abc";
		try {
			int number=Integer.parseInt(value);
			System.out.println(number);
		}
		catch(NumberFormatException e ) {
			System.out.println("Invalid number fortmat");
			System.out.println(e.getMessage());
		}
	}

}
