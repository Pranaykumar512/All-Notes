package Lambda;

public class ProgramDriver {
	public static void main(String[] args) {
//		below is using lambda 
		Calculator c1=(int a,int b)->{
			System.out.println(a+b);
		};
		c1.calculate(10,20);
		
		
		Calculator c3=(a,b)->{
			System.out.println(a*b);
			
		};
		c3.calculate(10, 20);
		
		
		Calculator c4=(a,b)->System.out.println(a/b);
		c4.calculate(20, 2);
		
		
		
		
		
		
//		using anonymous class 
		Calculator c2=new Calculator() {
			
			
			public void calculate(int a, int b) {
				System.out.println(a-b);
				
			}
		};
		c2.calculate(10,30);
		
	}
}
