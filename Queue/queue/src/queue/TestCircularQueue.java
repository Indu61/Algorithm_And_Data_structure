package queue;

import java.util.Scanner;

public class TestCircularQueue {

	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);
		CircularQueue q = new CircularQueue(10);
		int data, choice;
		char exitChoice;
		
		do {
			System.out.println("1.Insert\t2.Remove\t3.Peek\t4.print Queue\t5.exit\nEnter your choice");
			choice = s.nextInt();
			
			switch(choice)
			{
			case 1 : 
				System.out.println("Enter number to want insert ");
				data = s.nextInt();
				q.insert(data);
				break;
				
			case 2 :
				q.remove();
				break;
				
			case 3 :
				System.out.println("top elements in Stack "+q.peek());
				break;
				
			case 4 : 
//				q.printQueue();
				break;
				
			case 5 :
				System.exit(1);
				
			default : System.out.println("Enter correnct choice 1 to 5");
			}
			
			System.out.println("Do you want continue Y/N");
			exitChoice = s.next().charAt(0);
			
		}while(exitChoice != 'N');
	}
}
