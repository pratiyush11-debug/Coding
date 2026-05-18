
import java.util.Scanner;
public class stack{
	int top=-1;
	int minTop=-1;
	int size;
	int[] stack;
	int[] minStack;
	stack(int size){
		this.size=size;
		stack=new int[size];
		minStack=new int[size];
	}
	void push(int x){
		if(top==size-1){
			System.out.println("Stack Overflow!");
			return;
		}
		
		stack[++top]=x;
		if(minTop==-1|| x<=minStack[minTop]){
			minStack[++minTop]=x;
		}
		System.out.println("Pushed: " + x);
	}
	int pop(){
		if(top==-1){
			System.out.println("Stack Underflow!");
			return -1;
		}
	int val= stack[top--];
		if(val==minStack[minTop]){
			minTop--;
		}
		return val;
	}
	int peek(){
		if(top==-1){
			System.out.println("Stack is Empty!");
			return -1;
		}
		return stack[top];
	}
	void display(){
		if(top==-1){
			System.out.println("Stack is Empty!");
			return;
		}
		System.out.print("Stack elements: ");
		for(int i=0;i<=top;i++){
			System.out.print(stack[i] +" ");
		}
		System.out.println();
	}
	void minDisplay(){
		if(minTop==-1){
			System.out.println("Stack is Empty!");
			return;
		}
		System.out.println("Minimum element: " + minStack[minTop]);
		}
		
	
	public static void main(String[] args){
	Scanner sc =new Scanner(System.in);
		System.out.print("Enter stack capacity: ");
		int size=sc.nextInt();
		MinStackMain m = new MinStackMain(size);
		while(true){
		System.out.println("1. Push");
		System.out.println("2. Pop");
		System.out.println("3. Top");
		System.out.println("4. Get Min");
		System.out.println("5. Display");
		System.out.println("6. Exit");
		System.out.print("Choose option: ");
		int choice=sc.nextInt();
		switch(choice){
			case 1:
				System.out.print("Enter value: ");
				int x=sc.nextInt();
				m.push(x);
				break;
			case 2:
				int e=m.pop();
				if(e!=-1){
				System.out.println("Popped: " + e);
				}
				break;
			case 3:
				int topVal=m.peek();
				if(topVal!=-1)
				System.out.println("Top element: " + topVal);
				break;
			case 4:
				m.minDisplay();
				break;
			case 5:
				m.display();
				break;
			case 6:
				System.out.println("Exiting...");
				return;
			default:
				
				break;
		}
		}
	}
}