class Node{
    int data;
    Node next;

    Node(int data){
        this.data=data;
        this.next=null;
    }
}
public class Segregate_odd_and_even_nodes {
    public static void main(String[] args) {
        int []arr={1,2,3,4,5,6};
        Node head=conversion(arr);
        System.out.println("Before:");
        System.out.println();
        printLL(head);
        
        System.out.println();
        head=segreagate_odd_and_even(head);
        System.out.println("After:");
        System.out.println();
        printLL(head);
    }

    public static Node conversion(int []arr){
        int n=arr.length;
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
        if(head==null) return;
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
        System.out.print("null");
    }

    public static Node segreagate_odd_and_even(Node head){
        if(head==null) return null;
        Node odd=head;
        Node even=head.next;
        Node evenHead=head.next; //for connect odd and evn 

        while(even!=null && even.next!=null){
            odd.next=odd.next.next;
            odd=odd.next;
            even.next=even.next.next;
            even=even.next;
        }

        odd.next=evenHead;

        return head;
    }
}
