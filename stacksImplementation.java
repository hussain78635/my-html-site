class Node {
    int data;
    Node next;

    public Node(int data){
        this.data = data;
        this.next = null;
    }
}

class Stack{
    Node top;

    public Stack(){
        this.top = null;
    }
    public void push( int element){
        Node temp  = new Node(element);
        temp.next = top;
        top = temp;

    }

    public int pop(){
        int ele = top.data;
        top = top.next;
        return ele;
    }
}

  public class stacksImplementation {
    public static void main(String[]args){
        Stack s = new Stack();
        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);
        s.push(50);
        s.push(60);
        s.push(70);
        System.out.println(s.pop());
        System.out.println(s.pop());
        System.out.println(s.pop());
        System.out.println(s.pop());

    }
  }