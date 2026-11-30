class Node{
    int data;
    Node next;

    Node(int data){
        this.data=data;
        this.next=null;
    }
}

public class Insert_at_the_head {
    public static void main(String[] args) {
        int []arr={1,2,3,4};
        Node head=convertion(arr);
        System.out.println("Before:");
        printLL(head);
        System.out.println();
        System.out.println("After:");
        int val=5;
        head=insertAtHead(head,val);
        printLL(head);
    }

    public static Node convertion(int []arr){
        int n=arr.length;
        if(n==0){
            return null;
        }

        Node head=new Node(arr[0]);
        Node mover=head;
        for(int i=1;i<n;i++){
            Node temp=new Node(arr[i]);
            mover.next=temp;
            mover=temp;
        }
        return head;
    }

    public static void printLL(Node head){
        Node mover=head;
        while(mover!=null){
            System.out.print(mover.data+"->");
            mover=mover.next;
        }
        System.out.print("null");
    }

    public static Node insertAtHead(Node head,int val){
        if(head==null){
            Node temp=new Node(val);
            return temp;
        }
        Node temp=new Node(val);
        temp.next=head;
        return temp;
    }

}
