package FInheritance;
interface camera{
	void takePhotos();
}
interface multimedia{
	void playmusic();
}
class mobile implements camera,multimedia{

	@Override
	public void playmusic() {
		System.out.println("playing music:"+" mallepuvvula ganiki");
		
	}

	@Override
	public void takePhotos() {
		System.out.println("taking phots"+"pavan sir studnets");
		
	}
	
}

public class EMultipleInheritance {
	public static void main(String[] args) {
		mobile mobile=new mobile();
		mobile.playmusic();
		mobile.takePhotos();
		
	}

}
