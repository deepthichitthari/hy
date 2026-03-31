package com;
import java.util.Stack;
public class stackexample {
	public static void main(String[]args) {
		Stack<Integer>stack=new Stack<>();
		stack.push(10);
		stack.push(20);
		stack.push(30);
		System.out.println("stack:+stack");
		System.out.println("Topelement:"+stack.peek());
		System.out.println("popped:"+stack.pop());
		System.out.println("stack after pop:"+stack);
		System.out.println("position of 10:"+stack.search(10));
		System.out.println("Is stackempty:"+stack.isEmpty());
		System.out.println("size:"+stack.size());
		
	}

}
