import java.util.Scanner;

public class UserOfIntStack {

	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);
		MyIntStack st = new MyIntStack(6);
		int ch;
		int data;
		char exitChoice;
		
		do {
			System.out.println("1.Push\t2.Pop\t3.Peek\t4.Print stack 5.exit\nEnter Your Choice");
			ch = s.nextInt();
			
			switch(ch) {
			case 1 : System.out.println("Enter Element you want add");
			data = s.nextInt();
			st.push(data);
			break;
			
			case 2 : st.pop();
			break;
			
			case 3 : System.out.println("Top most element in array is "+st.peek());
			break;
			
			case 4 : st.printStack();
			break;
			
			case 5: System.exit(1);
			
			default : System.out.println("Enter Correct choice from 1 to 4");
			}
			
		System.out.println("Do you want continue Y/N");	
		exitChoice = s.next().charAt(0);
//		System.out.println(exitChoice);
			
		}while(exitChoice != 'N');
	}
}
