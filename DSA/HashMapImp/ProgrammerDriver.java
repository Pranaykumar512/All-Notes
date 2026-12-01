package HashMapImp;

public class ProgrammerDriver {
	public static void main(String[] args) {
		HashMap hmHashMap=new HashMap(5);
		hmHashMap.put(101,"allen");
		hmHashMap.put(101,"bunny");
		hmHashMap.put(101,"sunny");
		hmHashMap.put(106,"bunny");
		hmHashMap.put(111, "moon");
		hmHashMap.put(103, "honey");
		
		
		System.out.println(hmHashMap.get(206));
		
		
	}

}

