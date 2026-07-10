class Node {

     int data;
     Node next;
     Node(int val){
        int data=val;
        next=null;
     }
     public static void display(Node head) {
        if(head==null){
            System.out.print("Empty");
        }
        else{
            Node temp=head;
            while(temp.next!=null){
                temp=tem.next;
                System.out.print(temp.data+"->");
            }
        }
     }
     
     public static void main(String[] args){
        int n= sc.nextInt ();
        Node head=null;
        for(int i=0;i<n;i++){
            System.out.print("Enter the values");
            int val=sc.nextInt();
            Node newNode= new Node(val);
            Node temp= head;
            if (head==null){
                head=val;
            }
            else{
                while (temp.next!=null){
                    temp=temp.next;
                }
                temp.next=temp;
            }
        }

     }

     
}