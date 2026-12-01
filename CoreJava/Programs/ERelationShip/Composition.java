package ERelationShip;
// spotify has a playlist
class PlayList{//dependent
	String song;
	PlayList(String song){
		this.song=song;
	}
	
}
class Spotify{//depending
	String playList;
	PlayList p;
	Spotify(String playList,String  song){
		this.playList=playList;
		this.p=new PlayList(song);
	}
	
}



public class Composition {
	public static void main(String[] args) {
		Spotify s1=new Spotify("telugu", "mallelavana");
		Spotify s2=new Spotify("hindi", "agiki rat mera");
		System.out.println(s1.playList);
		System.out.println(s1.p.song);
		System.out.println(s2.playList);
		System.out.println(s2.p.song);
	}

}
