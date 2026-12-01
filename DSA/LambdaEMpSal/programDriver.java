package LambdaEMpSal;



public class programDriver {
	public static void main(String[] args) {
		
	
	
	SalaryCalculator salaryCalculator=(  employe)->{
		if(employe.experience<2) {
			System.out.println(employe.name+"\nbasicsalary: "+employe.basicSalary+"\nbonus: "+"no bonus" +"\nfinal salary: "+employe.basicSalary+"\n------------");
			return 0;
			
		}
		else if(employe.experience>2 && employe.experience<5) {
			System.out.println(employe.name+"\nbasicsalary: "+employe.basicSalary+"\nbonus: "+ employe.basicSalary*10/100 +"\nfinal salary: "+(employe.basicSalary+employe.basicSalary*10/100)+"\n-----------");
			return employe.basicSalary*10/100;
		}
		else if( employe.experience>5) {
			System.out.println(employe.name+"\nbasicsalary: "+employe.basicSalary+"\nbonus:"+ employe.basicSalary*20/100+"\nfinal salary: "+(employe.basicSalary+employe.basicSalary*20/100)+"\n-------------");
			
			return employe.basicSalary*20/100;
			
		}
		return 0;
		
	};
	
	Employee e1=new Employee(1, "Rohit", 50000, 6);
	printDetails(e1, salaryCalculator);
	salaryCalculator.calculateSalary(e1);
	
	
	
	
	
	
	
	
	
	
	
	Employee e2=new Employee(1, "Pranay", 50000, 1);
	salaryCalculator.calculateSalary(e2);
	Employee e3=new Employee(1, "Bunny", 50000, 3);
	salaryCalculator.calculateSalary(e3);

}

	
	public static void printDetails(Employee e1,SalaryCalculator salaryCalculator ) {
		System.out.println("employee name" +e1.name);
		System.out.println("basic salary"+e1.basicSalary);
		System.out.println("Bonus:"+(salaryCalculator.calculateSalary(e1)));
		System.out.println("final salary"+(e1.basicSalary+salaryCalculator.calculateSalary(e1)));
	
}
	}
