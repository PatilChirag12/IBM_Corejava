

class MethodsPractise{
// 1. Write a method to add two numbers
	public static int add(int x,int y)
	{
		return x+y;
	}
// 2. Write a method to add two numbers	
	public static int sub(int x, int y)
	{
		return x-y;	
	}

	public static int mul(int x, int y)
	{
		return x*y;
	}
	
	public static int div(int x, int y)
	{
		return x/y;
	}
	
	public static int maxi(int x, int y, int z)
	{
		int max;
		if (x >= y && x >= z)
		{
			max = x;
		}
		else if (y >= x && y>=z)
		{
			max = y;
		}
		else
		{
			max = z;
		}
		return max;	
	}
	
	public static int mini(int x, int y)
	{
	int mini;
		if (x > y)
		{
			mini = y;
		}
		else
		{
			mini = x;	
		}
	return mini;
	}
	
	public static void evenodd(int x)
	{
		if (x % 2 == 0)
		{
			System.out.println("Even");
		}
		else
		{
			System.out.println("Odd");
		}
	}
	
	public static void posneg(int x)
	{
		if (x > 0)
		{
			System.out.println("Positive");
		}
		else if (x < 0)
		{
			System.out.println("Negative");
		}
		else
		{
			System.out.println("Zero");
		}
	}

	
	public static void main(String[] args)
	{
		System.out.println(add(5,10));
		System.out.println(sub(5,10));
		System.out.println(mul(5,10));
		System.out.println(div(5,10));
		System.out.println(maxi(5,10,15));
		System.out.println(mini(5,19));
		evenodd(5);
		posneg(19);
	}
}