
package FInheritance;

class Animal{
	int age;
	String nameString;
	public Animal(int age,String nameString) {
		this.age=age;
		this.nameString=nameString;
	}
	public void eat() {
		System.out.println(nameString+" is eating ");
	}
}
class Dog extends Animal{
	public Dog(int age,String nameString) {
		super(age, nameString);
	}
	public void bark() {
		System.out.println(nameString+" is barking");
		
	}
}
class cat extends Animal{
	public cat(int age,String nameString) {
		super(age, nameString);
	}
	public void meow() {
		System.out.println(nameString+" is saying meow!!");
	}
}

public class CHirarchicalInheritance {
	public static void main(String[] args) {
		Animal animal=new Animal(2, "pig");
		animal.eat();
		Dog dog=new Dog(3, "tobby");
		dog.bark();
		cat cat=new cat(3, "junnu");
		cat.meow();
	}

}
