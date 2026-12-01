package ChromeForwardBackwardStack;

public class ProgrammerDriver {
	public static void main(String[] args) {
		BrowsrStack browsrStack=new BrowsrStack();
		browsrStack.visit("flipkart.com");
		browsrStack.visit("amazon.com");
		browsrStack.visit("myntra.com");
		System.out.println(browsrStack.currentStack.dataString);
		System.out.println(browsrStack.reload());
		browsrStack.back();
		System.out.println(browsrStack.reload());
		browsrStack.forward();
		System.out.println(browsrStack.reload());
		browsrStack.back();
		browsrStack.back();
		browsrStack.back();
		
		System.out.println(browsrStack.reload());
		
	}

}
