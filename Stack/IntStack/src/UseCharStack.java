import java.util.Scanner;

public class UseCharStack {

	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);
		MyCharStack st = new MyCharStack(10);
		char data, exitChoice;
		int choice;
		
		do {
			System.out.println("1.Push\t2.Pop\t3.Peek\t4.print stack\t5.exit\nEnter your choice");
			choice = s.nextInt();
			
			switch(choice)
			{
			case 1 : 
				System.out.println("Enter char to want add in stack ");
				data = s.next().charAt(0);
				st.push(data);
				break;
				
			case 2 :
				st.pop();
				break;
				
			case 3 :
				System.out.println("top elements in Stack "+st.peek());
				break;
				
			case 4 : 
				System.out.println(st);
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
