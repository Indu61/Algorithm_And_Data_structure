import java.util.Arrays;

public class MyCharStack {

	private int top;
	private char[] a;
	
	public MyCharStack()
	{
		top = -1;
		a = new char[10];
	}
	
	public MyCharStack(int s)
	{
		top = -1;
		a = new char[s];
	}
	
	public boolean isEmpty()
	{
		if(top == -1)
			return true;
		return false;
	}
	
	public boolean isFull()
	{
		if(top == a.length - 1)
			return true;
		return false;
	}
	
	public void push(char data)
	{
		if(isFull())
		{
			System.out.println("Stack is full");
			return;
		}
		top = top + 1;
		a[top] = data;
		System.out.println(data+" is Added");
		
	}
	
	public char pop()
	{
		if(isEmpty())
		{
			System.out.println("Stack is Empty");
			return '\0';
		}
		char temp = a[top];
		top = top - 1;
		return temp;
	}
	
	public char peek()
	{
		if(isEmpty())
		{
			System.out.println("Stack is Empty");
			return '\0';
		}
		return a[top];
	}
	
	@Override
	public String toString()
	{
		return Arrays.toString(a);
	}
	
}
