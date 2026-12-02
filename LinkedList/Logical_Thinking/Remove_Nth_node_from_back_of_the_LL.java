class Node{
    int data;
    Node next;

    Node(int data){
        this.data=data;
        this.next=null;
    }
}

public class Remove_Nth_node_from_back_of_the_LL {
    public static void main(String[] args) {
        int []arr={1,2,3,4,5};
        Node head=conversion(arr);
        System.out.println("Before:");
        System.out.println();
        printLL(head);
        System.out.println();
        int n=3;
        head=Remove_Nth_node(head,n);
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

    public static Node Remove_Nth_node(Node head,int n){
        Node dummyNode=new Node(-1);
        dummyNode.next=head;

        Node slow=dummyNode;
        Node fast=dummyNode;

        for(int i=0;i<=n;i++){
            fast=fast.next;
        }

        while(fast!=null){
            slow=slow.next;
            fast=fast.next;
        }

        slow.next=slow.next.next;
        return dummyNode.next; //becz n=len of the LL  kudutha head ah return pana mudiyathu
    }

}
