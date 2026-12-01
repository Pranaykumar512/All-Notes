package LambdaFood;


public class ProgramDriver {
	public static void processOrder(OrderStatus status,String orderId) {
		status.updateStatus(orderId);
	}
	public static void main(String[] args) {
		
		String order="ORD101";
		OrderStatus orderplaced=(String orderId)->{
			System.out.println("Ordid:"+orderId);
			System.out.println("Status: order placed");
		};
		OrderStatus packing=(String orderId)->{
			System.out.println("Ordid:"+orderId);
			System.out.println("Status: order packing");
		};
		OrderStatus delivery=(String orderId)->{
			System.out.println("Ordid:"+orderId);
			System.out.println("Status: delivery partner is assigned");
		};
		processOrder(orderplaced, order);
		
		
	}

}
