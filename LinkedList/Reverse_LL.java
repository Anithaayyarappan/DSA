class Node{
    int data;
    Node next;

    Node(int data){
        this.data=data;
        this.next=null;
    }
}

public class Reverse_LL{
    public static void main(String[] args) {
        int []arr={1,2,3,4,5};
        Node head=convertion(arr);
        System.out.println("Before:");
        printLL(head);
        System.out.println();
        System.out.println("After:");
        head=reverseLL(head);
        printLL(head);
    }

    public static Node convertion(int[] arr){
        Node head=new Node(arr[0]);
        Node mover=head;
        for(int i=1;i<arr.length;i++){
            Node temp=new Node(arr[i]);
            mover.next=temp;
            mover=temp;
        }
        return head;
    }

    public static void printLL(Node head){
        if(head==null) {
            return;
        }
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
        System.out.print("null");
    }

    public static Node reverseLL(Node head){
        if(head==null){
            return null;
        }
        Node temp=head;
        Node prev=null;
        Node front;
        while(temp!=null){
            front=temp.next;
            temp.next=prev;
            prev=temp;
            temp=front;
        }
        return prev; //prev become a head from backward
    }   
}