package FInheritance;



class Animal{
	int age;
	String name;
	public Animal(int age,String name) {
		this.name=name;
		this.age=age;
		
	}
	public void printDetails() {
		System.out.println("Animal name:"+name+"\nage:"+age);
	}
}
class Dog extends Animal{
	String bread;
	public Dog(int age,String name,String bread) {
		super(age, name);
		this.bread=bread;
	}
	public void printDetails() {
		System.out.println("Animal name:"+name+"\nage:"+age+"\nbread:"+bread);
	}
}

class puppy extends Dog{
	int weight;
	public puppy(int weight,int age,String name,String bread) {
		super(age, name, bread);
		this.weight=weight;

	}
	public void printDetails() {
		System.out.println("Animal name:"+name+"\nage:"+age+"\nbread:"+bread+"\nweight:"+weight);
	
	
}
}

public class BMultiLevelInheritance {
	public static void main(String[] args) {
		Animal animal=new Animal(5, "chitu");
		animal.printDetails();
		Dog dog=new Dog(10, "tobby", "GOldenRetriver");
		dog.printDetails();
		puppy puppy=new puppy(4, 2, "chotu", "blacky");
		puppy.printDetails();
		
	}
		
		
	}


