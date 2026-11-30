class Node{
    int data;
    Node next;

    Node(int data){
        this.data=data;
        this.next=null;
    }

    Node(int data,Node next){
        this.data=data;
        this.next=next;
    }
}

public class Print_arr_data {
    public static void main(String[] args) {
        int arr[]={0,1,2,3};
        Node head=convertion(arr);
        printLinkedList(head);
    }

    public static Node convertion(int []arr){
        int n=arr.length;
        if(n==0) return null;
        Node head=new Node(arr[0]);
        Node mover=head;
        for(int i=1;i<n;i++){
            Node temp=new Node(arr[i]);
            mover.next=temp;
            mover=temp;
        }
        return head;
    }

    public static void printLinkedList(Node head){
        Node mover=head;
        while(mover!=null){
            System.out.print(mover.data+"->");
            mover=mover.next;
        }     
        System.out.print("Null");   
    }
}
