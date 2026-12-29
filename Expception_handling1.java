package svpp3;

public class Expception_handling1 {
	public static void main(String[] args) {
		try {
			int a =10;
			int b=0;
			int r=a/b;
			System.out.println(r);
			
		}
		catch (Exception e ) {
			System.out.println("can't divided by zero");
			System.out.println(e.getMessage()); 
		}
	}

}
