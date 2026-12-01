package QueueImp;

public class ProgramDriver {
	public static void main(String[] args) {
		Queue queue=new Queue();
		queue.enqueue(10);
		queue.enqueue(20);
		queue.enqueue(30);
		System.out.println(queue.peek());

		queue.dequeue();
		queue.dequeue();
		queue.dequeue();
		System.out.println(queue.back);
		}

}
