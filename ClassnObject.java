class Employee
{	
// Variable Declaration
	int id;
	String name;
	static String companyname = "IBM";
// Static Area
	public static void main(String[] args)
	{
		Employee emp1 = new Employee();
		emp1.id = 101;
		emp1.name = "Chirag";
	System.out.println(emp1.id);
	System.out.println(emp1.name);
	emp1.EmpInfo();
	}
// Non-Static Area
	void EmpInfo()
	{
		System.out.println("__________________________");
		System.out.println(companyname);	
}

}