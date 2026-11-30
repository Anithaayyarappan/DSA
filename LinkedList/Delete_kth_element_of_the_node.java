class Node{
    int data;
    Node next;

    Node(int data){
        this.data=data;
        this.next=null;
    }
}

public class Delete_kth_element_of_the_node {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6};
        Node head=convertion(arr);
        System.out.println("Old LL:");
        printLL(head);
        System.out.println();
        int k=3;
        head=deletKthEle(head,k);
        System.out.println("delete kth element:");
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

    public static Node deletKthEle(Node head,int k){
        if(head==null) return null;
        if(k==1){
            head=head.next;
            return head;
        }
        int cnt=0;
        Node temp=head;
        Node prev=null;
        while(temp!=null){
            cnt++;
            if(cnt==k){
                prev.next=prev.next.next;
                break;
            }
            prev=temp;
            temp=temp.next;
        }
        return head;
    }
}
