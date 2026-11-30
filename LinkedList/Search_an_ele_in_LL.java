class Node{
    int data;
    Node next;

    Node(int data){
        this.data=data;
        this.next=null;
    }
}

public class Search_an_ele_in_LL {
    public static void main(String[] args) {
        Node head=new Node(1);
        head.next=new Node(2);
        head.next.next=new Node(3);
        head.next.next.next=new Node(4);
        
        int target=5;
        if(searchLL(head,target)){
            System.out.println(target+" is found");
        }
        else{
            System.out.println(target+" is not found");
        }

        printLL(head);
    }

    public static void printLL(Node head){
        Node mover=head;
        while(mover!=null){
            System.out.print(mover.data+"->");
            mover=mover.next;
        }
        System.out.print("null");
    }

    public static boolean searchLL(Node head,int target){
        if(head==null){
            return false;
        }
        Node mover=head;
        while(mover!=null){
            if(mover.data==target){
                return true;
            }
            mover=mover.next;
        }
        return false;
    }
}
