import java.util.ArrayList;
import java.util.List;

class Node{
    int data;
    Node next;
    Node prev;

    Node(int data){
        this.data=data;
        this.next=null;
        this.prev=null;
    }
}
public class Insertion_of_the_DLL {
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        Node head=covertListToDLL(list);

        System.out.println("Before:");
        printDLL(head);
        int val=1;
        int pos=3;
        // head=insertion_before_at_head(head,val);
        // head=insertion_before_at_tail(head,val);
        head=insertBeforeKthPosition(head,val,pos);
        System.out.println();
        System.out.println("After:");
        printDLL(head);
    }

    public static Node covertListToDLL(List<Integer> arr){
        int n=arr.size();
        if(n==0) return null;
        Node head=new Node(arr.get(0));
        Node mover=head;
        for(int i=1;i<n;i++){
            Node temp=new Node(arr.get(i));
            mover.next=temp;
            temp.prev=mover;
            mover=temp;
        }
        return head;
    }


    public static void printDLL(Node head){
        if(head==null){
            System.out.println("null");
            return;
        }

        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
        System.out.println("null");
    }

    public static Node insertion_before_at_head(Node head,int x){
        if(head==null){
            Node newHead=new Node(x);
            newHead.next=null;
            newHead.prev=null;
            return newHead;
        }

        Node newHead=new Node(x);
        newHead.next=head;
        head.prev=newHead;
        newHead.prev=null;
        return newHead;
    }

    public static Node insertion_before_at_tail(Node head,int x){
        if(head==null){
            Node newHead=new Node(x);
            newHead.next=null;
            newHead.prev=null;
            return newHead;
        }

        if(head.next==null){
            return insertion_before_at_head(head, x);
        }

        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }

        Node back=temp.prev;
        Node newNode=new Node(x);
        newNode.next=temp;
        temp.prev=newNode;
        newNode.prev=back;
        back.next=newNode;
        
        return head;
    }

    public static Node insertBeforeKthPosition(Node head, int X, int K) {
        // Your code goes here
        if(head==null){
            Node newHead=new Node(X);
            newHead.next=null;
            newHead.prev=null;
            return newHead;
        }
        
        Node temp=head;
        int cnt=0;
        Node back=null;
        Node front=null;
        while(temp!=null){
            cnt++;
            if(cnt==K){
                if(temp.prev==null && temp.next==null || K==1){
                    Node newHead=new Node(X);
                    newHead.next=head;
                    head.prev=newHead;
                    newHead.prev=null;
                    return newHead;
                }

                Node newNode=new Node(X);
                newNode.next=temp;
                temp.prev=newNode;
                back.next=newNode;
                newNode.prev=back;
                break;
            }
            temp=temp.next;
            back=temp.prev;
            front=temp.next;
        }
        return head;
    }
}
