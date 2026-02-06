package collectiondemo;

import java.util.Stack;

public class StackDemo {

	public static void main(String[] args) {
		Stack<Integer> s1 = new Stack<Integer>();
		
		boolean res = s1.empty();
		System.out.println("Is stack empty : "+res);
		
		s1.push(5);
		s1.push(50);
		s1.push(42);
		s1.push(29);
		s1.push(31);
		
		System.out.println("Elements of stack: "+s1);

		s1.pop();
		System.out.println("After deleting element of stack: "+s1);
		s1.pop();
		s1.pop();
		System.out.println("After deleting multiple element of stack: "+s1);
		
		System.out.println("Top element of stack: "+s1.peek());
		System.out.println("Index of 50 Element of stack: "+s1.search(50));
		
		System.out.println("Index of 40 Element of stack: "+s1.search(40));
	}

}
