class Node{
    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next = null;
    }
}

class stack{
    Node top;
    public stack(){
        this.top = null;
    }
    public void push(int element){
        Node temp = new Node(element);
        temp.next = top;
        top = temp;

    }

    public int pop(){
        int ele = top.data;
        top = top.next;
        return ele;
    }
    public int peek(){
        return top.data;
    }

    public boolean isEmpty(){
        return top ==null;
    }

    }


public class stacksImplementation2 {
    public static void main(String[]args){
        stack s = new stack();
        System.out.println(s.isEmpty());
        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);
        s.push(50);
        s.push(60);
        s.push(70);
        System.out.println(s.isEmpty());
        System.out.println(s.peek());
        System.out.println(s.pop());
        System.out.println(s.pop());
        System.out.println(s.pop());

    }
  }
