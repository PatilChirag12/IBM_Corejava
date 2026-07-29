class Practise
{
int x;
private int z; 
String y; 
public int getZ(){
	return z;
} 
// Parameterised Constructure
	Practise(int a, String b)
	{
		x = a;
		y = b;
		
		System.out.println("I m Parameterised Constructure");
	}

// User defined Constructure
	Practise()
	{
		int a = 5;
		String b = "CP";
		System.out.println("I m User defined Constructure");
	}
	
	
	public void getvalues()
	{
		System.out.println(x);
		System.out.println(y);
	}
	
	public static void main(String[] args)
	{
		Practise p1 = new Practise(5, "Chirag");
		Practise p2 = new Practise();
		p1.getvalues();
		System.out.println("______________________________");
		p2.getvalues();
	}
}
