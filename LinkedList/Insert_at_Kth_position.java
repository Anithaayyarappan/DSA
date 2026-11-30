class Node{
    int data;
    Node next;

    Node(int data){
        this.data=data;
        this.next=null;
    }
}

public class Insert_at_Kth_position {
    public static void main(String[] args) {
        int []arr={1,2,3,4};
        Node head=convertion(arr);
        System.out.println("Before:");
        printLL(head);
        System.out.println();
        System.out.println("After:");
        int x=2;
        int k=1;
        head=insertAtKthPos(head,x,k);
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

    public static Node insertAtKthPos(Node head,int x,int k){
        if(head==null){
            if(k==1){
                Node temp=new Node(x);
                return temp;
            }
            else{
                return null;
            }
        }

        if(k==1){
            Node temp=new Node(x);
            temp.next=head;
            return temp;
        }

        int cnt=0;
        Node temp=head;
        while(temp!=null){
            cnt++;
            if(cnt==k-1){
                Node newNode=new Node(x);
                newNode.next=temp.next;
                temp.next=newNode;
            }
            temp=temp.next;
        }
        return head;
    }

}
