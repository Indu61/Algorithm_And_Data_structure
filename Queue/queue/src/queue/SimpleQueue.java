package queue;

public class SimpleQueue {

	private int front;
	private int rear;
	private int[] a;
	
	public SimpleQueue()
	{
		front = rear = -1;
		a = new int[10];
	}
	
	public SimpleQueue(int size)
	{
		front = rear = -1;
		a = new int[size];
	}
	
	public boolean isEmpty()
	{
		if((front == -1) || front == rear + 1)
		{
			return true;
		}
		return false;
	}
	
	public boolean isFull()
	{
		if(rear == a.length - 1)
		{
			return true;
		}
		return false;
	}
	
	public void insert(int data)
	{
		if(isFull())
		{
			System.out.println("Queue is full");
			return;
		}
		else if(front == -1)
		{
			front = front + 1;
		}
		rear = rear + 1;
		a[rear] = data;
		System.out.println(a[rear]+"is inserted");
	}
	
	public int remove()
	{
		if(isEmpty())
		{
			System.out.println("Queue is empty");
		}
		int temp = a[front];
		front = front + 1;
		return temp;
	}
	
	public int peek()
	{
		if(isEmpty())
		{
			System.out.println("Stack Empty");
			return -1;
		}
		return a[front];
	}
	
	
	public void printQueue()
	{
		for(int i = front; i<= rear; i++)
		{
			System.out.print(a[i]+" ");
		}
	}
}
