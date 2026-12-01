import java.util.*;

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
public class Convert_list_to_DLL{
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);

        Node head=covertListToDLL(list);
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
}