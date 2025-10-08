package queue;

public class CircularQueue {

	private int front;
	private int rear;
	private int[] a;
	
	public CircularQueue()
	{
		front = rear = -1;
		a = new int[10];
	}
	
	public CircularQueue(int s)
	{
		front = rear = -1;
		a = new int[s];
	}
	
	public boolean isEmpty()
	{
		if((front == -1) || (front == rear + 1))
		   return true;
		return false;
	}
	
	public boolean isFull()
	{
		if(rear == a.length - 1)
			return true;
		return false;
	}
	
	public void insert(int data)
	{
		if(isFull())
		{
			System.out.println("Stack is full");
			return;
		}
		else if(front == -1)
		{
			front = rear = 0;
		}
		else if(rear == a.length - 1)
		{
			rear = 0;
		}
		else
		{
			rear = rear + 1;
		}
		a[rear] = data;
		System.out.println(a[rear]+" is inserted");
	}
	
	public int remove()
	{
		if(isEmpty())
		{
			System.out.println("stack is empty");
		    return -1;
		}
		int temp = a[rear];
		if(rear == front)
		{
			front = rear = -1;
		}
		else if(front == a.length - 1)
		{
			front = 0;
		}
		else
		{
			front = front + 1;
		}
		return temp;
	}
	
	public int peek()
	{
		if(isEmpty())
		{
			System.out.println("stak is empty");
			return -1;
		}
		return a[front];
	}
}
