package com;

public class customstack {
int top=-1;
int arr[]=new int[10];
void push(int value) {
	top++;
	arr[top]=value;
	
}
int pop() {
	int data=arr[top];
	top--;
	return data;
	}
void display() {
	for(int i=0;i<=top;i++) {
		System.out.println(arr[i]);
		
	}
}
public static void main(String[]args){
	customstack ss=new customstack();
	ss.push(60);ss.push(70);ss.push(80);
	ss.display();
	ss.pop();
	System.out.println("after pop");
	ss.display();
	}
}
