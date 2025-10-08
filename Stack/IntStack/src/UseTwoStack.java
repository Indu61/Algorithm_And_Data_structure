import java.util.*;

public class UseTwoStack {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		TwoStack st = new TwoStack(5);
		int data, choice;
		char exitChoice;
		
		do {
			System.out.println("1.PushA\t2.PushB\t3.PopA\t4.PopB\t5.PeekA\t6.PeekB\t7.PrintA\t8.PrintB\nEnter your Choice");
			choice = s.nextInt();
			
			switch(choice)
			{
			case 1 :
				System.out.println("Enter Element you want push: ");
				data = s.nextInt();
				st.pushA(data);
				break;
				
			case 2 :
				System.out.println("Enter Element you want push: ");
				data = s.nextInt();
				st.pushB(data);
				break;
				
			case 3 :
				st.popA();
				break;
				
			case 4 :
				st.popB();
				break;
				
			case 5 :
				if(st.peekA() == -999)
				{
					System.out.println("stack A is empty");
				}
				else
				{
					System.out.println(st.peekA()+" is peek elemnets of stack A");
				}
				break;
				
			case 6 :
				if(st.peekB() == -999)
				{
					System.out.println("stack B is empty");
				}
				else
				{
					System.out.println(st.peekB()+" is peek elemnets of stack A");
				}
				break;
				
			case 7 : 
				st.printA();
				break;
				
			case 8 : 
				st.printB();
				break;
				
//			case 9 :
//				System.exit(1);
			
			default :
				System.out.println("enter right choice");
			}
			System.out.println("Do you want exit");
			exitChoice = s.next().charAt(0);
			
		}while(exitChoice != 'N');
		
		s.close();
		
		
	}

}
