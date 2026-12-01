package AnonymousFood;



public class ProgramDriver {
	
	public static void processOrder(OrderStatus status,String orderId) {
		status.updateStatus(orderId);
		
		
	}
	public static void main(String[] args) {
		
		
		
		OrderStatus o1=new OrderStatus() {
			
			
			@Override
			public void updateStatus(String orderId) {
				System.out.println("Order Id:"+"ORD11");
				System.out.println("Status: order has been placed successfully\n");
				
			}
			
		};
		
		OrderStatus o2=new OrderStatus() {
			
			@Override
			public void updateStatus(String orderId) {
				
					System.out.println("Order Id:"+"ORD11");
					System.out.println("Status: Food is being prepared\n");
					
				
				
			}
		};
		
		OrderStatus o3=new OrderStatus() {
			
			@Override
			public void updateStatus(String orderId) {
				System.out.println("Order Id:"+"ORD11");
				System.out.println("Status: Delivery patner is on the way\n");
				
			}
		};
		
		processOrder(o1,"011");
		processOrder(o2,"011");
		processOrder(o3,"011");
		
		
//		o1.updateStatus("ORD11");
//		o2.updateStatus("ORD11");
//		o3.updateStatus("ORD11");
	}

}
