
public class MyIntStack {

	private int top;
	private int[] a;
	
	public MyIntStack()
	{
		top = -1;
		a = new int[10];
	}
	
	public MyIntStack(int s)
	{
		top = -1;
		a = new int[s];
	}
	
	public boolean isEmplty()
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
	
	public void push(int data)
	{
		if(isFull())
		{
			System.out.println("Stack is full can not push value( stack overflow)");
		}
		else
		{
			top = top + 1;
			a[top] = data;
			System.out.println("Element pushed in stack");
		}
	}
	
	public int pop()
	{
		if(isEmplty())
		{
			System.out.println("Stack is Empty");
			return -1;
		}
		
		int temp = a[top];
		top = top - 1;
		return temp;
	}
	
	public int peek()
	{
		if(isEmplty())
		{
			System.out.println("Stack is Empty");
			return -1;
		}
		int temp = a[top];
		return temp;
	}
	
	public void printStack()
	{
		if(isEmplty())
		{
			System.out.println("Stack is Empty");
		}
		else
		{
			int temp = top;
			while(temp >= 0)
			{
				System.out.print(a[temp]+" ");
				temp = temp - 1;
			}
		}
		
	}
}
