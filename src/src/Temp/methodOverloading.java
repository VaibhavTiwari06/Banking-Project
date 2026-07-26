package Temp;

class Parent{
	private int variable1 ;
	private int variable2 ;
	public int getVariable1() {
		return variable1;
	}
	public void setVariable1(int variable1) {
		this.variable1 = variable1;
	}
	public int getVariable2() {
		return variable2;
	}
	public void setVariable2(int variable2) {
		this.variable2 = variable2;
	}
	public Parent(int variable1, int variable2) {
		super();
		this.variable1 = variable1;
		this.variable2 = variable2;
	}
	
	public int add(int a  , int b ) {
		return a + b ;
	}
	public int add(int a , int b , int c) {
		return a + b + c ;
	}
	public String add(String a , int b) {
		return a + b;
	}
	public String add(int a , String b) {
		return "HAHA, !" ;
	}
}

class Child extends Parent {
	private int childVar1;
	private int childVar2 ;
	public Child(int variable1, int variable2, int childVar1, int childVar2) {
		super(variable1, variable2);
		this.childVar1 = childVar1;
		this.childVar2 = childVar2;
	}
	public int getChildVar1() {
		return childVar1;
	}
	public void setChildVar1(int childVar1) {
		this.childVar1 = childVar1;
	}
	public int getChildVar2() {
		return childVar2;
	}
	public void setChildVar2(int childVar2) {
		this.childVar2 = childVar2;
	}
	
	@Override
	public int add(int a , int b) {
		return a* b ;
	}
}

public class methodOverloading {
	public static void main(String ar[]) {
		
	}
}
