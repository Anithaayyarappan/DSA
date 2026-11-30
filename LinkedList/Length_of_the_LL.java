class Node{
    int data;
    Node next;

    Node(int data){
        this.data=data;
        this.next=null;
    }
}

public class Length_of_the_LL {
    public static void main(String[] args) {
        int []arr={1,2,7,7,5,3,4,5};
        Node head=conversion(arr);
        printLL(head);
        System.out.println();
        System.out.println("Length: "+Length_of_the_LL(head));
    }

    public static Node conversion(int []arr){
        int n=arr.length;
        Node head=new Node(arr[0]);
        Node mover=head;
        for(int i=1;i<n;i++) {
            Node temp=new Node(arr[i]);
            mover.next=temp;
            mover=temp;
        }
        return head;
    }

    public static void printLL(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
        System.out.print("null");
    }

    public static int Length_of_the_LL(Node head){
        int cnt=0;
        Node temp=head;
        while(temp!=null){
            cnt++;
            temp=temp.next;
        }
        return cnt;
    }
}
