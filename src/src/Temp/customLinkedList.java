package Temp;

class Node {
	private int data ;
	private Node next ;
	public Node(int data, Node next) {
		super();
		this.data = data;
		this.next = next;
	}
	public int getData() {
		return data;
	}
	public void setData(int data) {
		this.data = data;
	}
	public Node getNext() {
		return next;
	}
	public void setNext(Node next) {
		this.next = next;
	}
}

class LinkedList {
	Node N  = null ;
	public void add(int val) {
		if(N == null) {
			N  = new Node(val , null) ;
		}
		else {
			Node i;
			for(i = N ;i.getNext() != null ; i = i.getNext());
			i.setNext(new Node(val , null));
		}
	}
	
	public void Display() {
		System.out.println();
		for(Node i = N ;i.getNext() != null ;i = i.getNext()) {
			System.out.print(i.getData() + " ");
		}
	}
	
	public void  addFirst(int val) {
		N = new Node(val , N) ;
	}
	
	public void removeLast() {
		Node i ;
		for(i = N ;i.getNext().getNext() != null ; i = i.getNext());
		i.setNext(null);
	}
	public void removeFirst() {
		if(N != null ) N = N.getNext(); 
	}
	public void addLast(int val) {
		add(val);
	}
	
}
public class customLinkedList {
	
}
