class Node{
    int data;
    Node next;

    Node(int data){
        this.data=data;
        this.next=null;
    }
}
public class Sort_a_LL_0s_1s_2s {
    public static void main(String[] args) {
        int []arr={0,2,2,0,2};
        Node head=conversion(arr);
        System.out.println("Before:");
        System.out.println();
        printLL(head);
        
        System.out.println();
        head=sortLL0s1s2s(head);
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

    public static Node sortLL0s1s2s(Node head){
        Node ZeroHead=new Node(-1);
        Node OneHead=new Node(-1);
        Node TwoHead=new Node(-1);
        Node zero=ZeroHead;
        Node one=OneHead;
        Node two=TwoHead;
    
        Node temp=head;
        while(temp!=null){
            if(temp.data==0){
                zero.next=temp;
                zero=zero.next;
            }
            else if(temp.data==1){
                one.next=temp;
                one=one.next;
            }
            else{
                two.next=temp;
                two=two.next;
            }
            temp=temp.next;
        }

        if(OneHead.next!=null){
            zero.next=OneHead.next;
        }
        else{
            zero.next=TwoHead.next;
        }

        one.next=TwoHead.next;
        two.next=null;

        if(ZeroHead.next!=null){
            return ZeroHead.next;
        }
        else if (OneHead.next!=null) {
            return OneHead.next;
        }
        return TwoHead.next;
    }
}
