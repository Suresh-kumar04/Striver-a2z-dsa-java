package Stack.MinStack;

public class UsingNode {
    //O(1) , O(3N)
    private record Node(int min , int val , Node next) {}
    Node head;
    
    public void push(int x) {
        if(head == null) head = new Node(x , x , null);
        else head = new Node(Math.min(x , head.min ) ,x , head);
    }
    
    public void pop() {
        head = head.next;
    }
    
    public int top() {
        return head.val;
    }
    
    public int getMin() {
        return head.min;
    }
}
