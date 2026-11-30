class Node{
    int data;
    Node next;

    Node(int data1){
        this.data=data1;
        this.next=null;
    }
}
public class Convert_arr_to_LL{
    public static void main(String[] args){
        int arr[]={1,2,3,4};
        Node head=convertion(arr);
        System.out.println(head);
    }

    public static Node convertion(int[] arr){
        Node head=new Node(arr[0]);
        Node mover=head;
        for(int i=1;i<arr.length;i++){
            Node temp=new Node(arr[i]);
            mover.next=temp;
            mover=temp;
        }
        return head;
    }
}