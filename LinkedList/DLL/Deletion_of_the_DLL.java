import java.util.ArrayList;
import java.util.List;

class Node{
    int data;
    Node prev;
    Node next;

    Node(int data){
        this.data=data;
        this.prev=null;
        this.next=null;
    }
}
public class Deletion_of_the_DLL {
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        Node head=covertListToDLL(list);
        System.out.println("Before:");
        printDLL(head);
        System.out.println();
        System.out.println("After:");
        // head=DeleteHeadOfDLL(head);
        // printDLL(head);
        // head=DeleteTailOfDll(head);
        // printDLL(head);
        // int k=1;
        // head=DeleteKthElement(head,k);
        // printDLL(head);
        
        //remove panra element head ah erukathu
        Node temp = head;
        while(temp.data != 30){
            temp = temp.next;
        }
        removingGnNode(temp);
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
        }

        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+"-><-");
            temp=temp.next;
        }
        System.out.println("null");
    }

    public static Node DeleteHeadOfDLL(Node head){
        if(head==null) return null;
        if(head.prev==null && head.next==null) return null;

        Node temp=head;
        head=temp.next;
        head.prev=null;
        temp.next=null;
        return head;
    }

    public static Node DeleteTailOfDll(Node head){
        if(head==null) return null;
        if(head.next==null) return null;

        Node temp=head;

        while(temp.next!=null){
            temp=temp.next;
        }

        Node back = temp.prev;
        back.next=null;
        temp.prev=null;
        return head;
    }

    public static Node DeleteKthElement(Node head,int k){
        if(head==null) return null;
        int cnt=0;
        Node temp=head;
        Node back=null;
        Node front=null;
        while(temp!=null){
            cnt++;
            if(cnt==k){
                if(temp.prev==null){
                    return DeleteHeadOfDLL(head);
                }

                if(temp.next==null){
                    return DeleteTailOfDll(head);
                }

                back.next=front;
                front.prev=back;
                temp.prev=null;
                temp.next=null;
                break;
            }
            temp=temp.next;
            back=temp.prev;
            front=temp.next;
        }
        return head;
    }

    public static void removingGnNode(Node node){
        Node temp=node;
        Node back=node.prev;
        Node front=node.next;

        back.next=front;
        front.prev=back;
        temp.prev=null;
        temp.next=null;
        
    }
}
