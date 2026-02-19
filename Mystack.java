class Mystack{
int[] stk;
	int top=-1;
	int capacity;
	public Mystack() {
		stk=new int[capacity];
		this.capacity=capacity;
	}
	
	public void push(int ele) {
		if(top==capacity-1) {
			System.out.println("stack overflow");
			return;
			
		}
		stk[++top]=ele;
	}
	public int pop() {
		if(top==-1) {
			System.out.println("stack id underflow");
			return 0;
		}
		return stk[top--];
	}
	public int size() {
		return top+1;
	}
	public String toString() {
		String str="[";
				for(int i=0;i<top;i++) {
					str=str+stk[i]+" ";
				}
		return str+"]";
	}
	public int peek() {
		if(top==-1) {
			System.out.println("stack underflow");
		}
		return stk[top];
	}
public static void main(String[] args) {
	Mystack ms=new Mystack();
	ms.push(25);
	ms.push(45);
	ms.push(67);
	ms.push(56);
	ms.push(43);
	System.out.println(ms);
	System.out.println(ms.pop());
	System.out.println(ms.pop());
	System.out.println(ms);
	System.out.println(ms.peek());
	System.out.println(ms.peek());
	System.out.println(ms.size());
	ms.push(78);
	
}

}