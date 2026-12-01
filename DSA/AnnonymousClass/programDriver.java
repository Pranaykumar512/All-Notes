package AnnonymousClass;

public class programDriver {
	public static void main(String[] args) {
		CalciImp c1=new CalciImp() {
			
			@Override
			public void sub(int a, int b) {
				System.out.println(a-b);
				
			}
			
			@Override
			public void add(int a, int b) {
				System.out.println(a+b);
				
			}
		};
		
		CalciImp c2 =new CalciImp() {
			
			@Override
			public void sub(int a, int b) {
				System.out.println("SUB:"+(a-b));
				
			}
			
			@Override
			public void add(int a, int b) {
				System.out.println("add:"+(a+b));
				
			}
		};
		c1.add(10, 20);
		c1.sub(20, 30);
		c2.add(20, 60);
		c2.sub(20, 50);
	}

}
