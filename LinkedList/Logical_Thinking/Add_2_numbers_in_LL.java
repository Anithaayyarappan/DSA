import java.util.*;
class Node{
    int data;
    Node next;

    Node(int data){
        this.data=data;
        this.next=next;
    }
}

public class Add_2_numbers_in_LL {
    public static void main(String[] args) {
        List<Integer> list1=new ArrayList<>();
        list1.add(3);
        list1.add(5);
        List<Integer> list2=new ArrayList<>();
        list2.add(4);
        list2.add(5);
        list2.add(9);
        list2.add(9);

        Node head1=convert_list_to_LL(list1);
        System.out.println("List 1");
        printLL(head1);
        System.out.println();
        Node head2=convert_list_to_LL(list2);
        System.out.println("List 2");
        printLL(head2);
        System.out.println();

        Node head=add_2_numbers(head1,head2);
        System.out.println("Result:");
        printLL(head);
        System.out.println();

    }

    public static Node convert_list_to_LL(List<Integer> list){
        int n=list.size();
        Node head=new Node(list.get(0));
        Node mover=head;
        for(int i=1;i<n;i++){
            Node temp=new Node(list.get(i));
            mover.next=temp;
            mover=temp;
        }
        return head;
    }    

    public static void printLL(Node head){
        if(head==null){
            return;
        }

        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
        System.out.print("null");
    }

    public static Node add_2_numbers(Node head1,Node head2){
        Node t1=head1;
        Node t2=head2;
        Node dummyNode=new Node(-1);  //for avoiding to separate logic for initial node
        Node curr=dummyNode;
        int carry=0;

        while(t1!=null || t2!=null){
            int sum=carry;
            if(t1!=null){
                sum+=t1.data;
            }
            if(t2!=null){
                sum+=t2.data;
            }

            Node newNode=new Node(sum%10);
            carry=sum/10;
            curr.next=newNode;
            curr=newNode;

            if(t1!=null){
                t1=t1.next;
            }
            if(t2!=null){
                t2=t2.next;
            }
        }

        Node newNode=new Node(carry);
        curr.next=newNode;

        return dummyNode.next;
    }
}
