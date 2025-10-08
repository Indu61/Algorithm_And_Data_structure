
public class TwoStack {
	
	private int topA;
	private int topB;
	private int[] a;
	
	public TwoStack()
	{
		a = new int[5];
		topA = -1;
		topB = a.length;
	}
	
	public TwoStack(int s)
	{
		a = new int[s];
		topA = -1;
		topB = s;
	}
	
	public boolean isEmptyA()
	{
		if(topA == -1)
			return true;
		return false;
	}
	
	public boolean isEmptyB()
	{
		if(topB == a.length)
			return true;
		return false;
	}
	
	public boolean isFull()
	{
		if(topA == topB - 1)
			return true;
		return false;
	}
	
	public void pushA(int data)
	{
		if(isFull())
		{
			System.out.println("Stack A is full");
			return;
		}
		topA++;
		a[topA] = data;
		System.out.println(a[topA]+" element added in stack A");
	}
	
	public void pushB(int data)
	{
		if(isFull())
		{
			System.out.println("stack B is full");
			return;
		}
		topB--;
		a[topB] = data;
		System.out.println(a[topB]+" element added in stack A");
	}
	
	public int popA()
	{
		int d = -999;
		if(isEmptyA())
		{
			System.out.println("Stack A is Empty");
			return d;
		}
		d = a[topA];
		topA--;
		return d;
	}
	
	public int popB()
	{
		int d = -999;
		if(isEmptyB())
		{
			System.out.println("Stack B is Empty");
			return d;
		}
		d = a[topB];
		topB++;
		return d;
	}
	
	public int peekA()
	{
		int d = -999;
		if(isEmptyA())
		{
			System.out.println("Stack A is Empty");
			return d;
		}
		d = a[topA];
		return d;
	}
	
	public int peekB()
	{
		int d = -999;
		if(isEmptyB())
		{
			System.out.println("Stack B is Empty");
			return d;
		}
		d = a[topB];
		return d;
	}
	
	public void printA()
	{
		if(isEmptyA())
		{
			System.out.println("Stack A is Empty");
			return;
		}
		for(int i=0; i<= topA; i++)
		{
			System.out.print(a[i]+" ");
		}
	}
	
	public void printB()
	{
		if(isEmptyB())
		{
			System.out.println("Stack B is Empty");
			return;
		}
		for(int i=a.length-1; i>=topB; i--)
		{
			System.out.println(a[i]+" ");
		}
	}
}
