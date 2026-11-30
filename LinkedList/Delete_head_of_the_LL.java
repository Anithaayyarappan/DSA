class Node{
    int data;
    Node next;

    Node(int data){
        this.data=data;
        this.next=null;
    }
}

public class Delete_head_of_the_LL {
    public static void main(String[] args) {
        int arr[]={1,2,3,4};
        Node head=convertion(arr);
        System.out.println("Old LL:");
        printLL(head);
        System.out.println();
        head=deleteHead(head);
        System.out.println("Delete Head");
        printLL(head);
    }

    public static Node convertion(int []arr){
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
        Node mover=head;
        while(mover!=null){
            System.out.print(mover.data+"->");
            mover=mover.next;
        }
        System.out.print("Null");
    }

    public static Node deleteHead(Node head){
        if(head==null){
            return null;
        }

        if(head.next==null){
            return null;
        }

        head=head.next;
        return head;
    }
}
