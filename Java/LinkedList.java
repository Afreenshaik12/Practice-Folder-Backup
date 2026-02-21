public class LinkedList{
    public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }

    public static Node head;
    public static Node tail;
    public static int size;
    
    public void addlast(int data){
        Node newNode=new Node(data);
        size++;
        if(head==null){
            head=tail=newNode;
        }
        tail.next=newNode;
        tail=newNode;

    }

    public void addfirst(int data){
        Node newNode=new Node(data);
        size++;
        if(head==null){
            head=tail=newNode;//if ll is empty
            return;
        }
        newNode.next=head;
        head=newNode;
    }

    public void add(int idx,int data){
        if(idx==0){
            addfirst(data);
            return ;
        }
        Node newNode= new Node(data);
        size++;
        Node temp=head;
        int i=0;

        while(i < idx-1){
            temp=temp.next;
            i++;
        }

        newNode.next=temp.next;
        temp.next=newNode;
    }

    public int removefirst(){
        if(size==0){
            System.out.println("LL is empty");
            return Integer.MIN_VALUE;
        }
        else if(size == 1){
            int val=head.data;
            head = tail = null;
            size=0;
            return val;
        }
        int val=head.data;
        head=head.next;
        size--;
        return val;
    }

    public int removelast(){
        if(size==0){
            System.out.println("LL is empty");
            return Integer.MAX_VALUE;
        }
        else if(size == 1){
            int val=head.data;
            head=tail=null;
            size=0;
            return val;
        }
        int val=head.data;
        Node prev=head;
        for(int i=0;i<size-2;i++){
            prev=prev.next;
        }
        prev.next=null;
        tail=prev;
        size--;
        return val;
    }

    public int search_linear(int key){//O(n)
        Node temp=head;
        int i=0;
        if(size == 0){
            System.out.println("LL is empty");
            return -1;
        }
        else if(size == 1){
            if(temp.data == key){
                return 0;
            }
        }
        while(temp != null){
            if(temp.data == key){
                return i;
            }
            i++;
            temp=temp.next;
        }
        return -1;
    }


    public void reverse(){//O(n)
        Node prev=null;
        Node curr=tail=head;//if we reverse the ll head becomes the tail
        Node next;

        while(curr != null){
            next = curr.next;
            curr.next=prev;
            prev = curr;//prev points to curr now
            curr = next; 
        }
        head=prev;
    }

    public void remove_n_end(int n){
        Node prev=null;
        Node curr=head;
        Node next;
        int i=0;
        while(i < size-n){
            prev=curr;
            curr=curr.next;
            i++;
            continue;
        }
        System.out.println("the data at the nth is "+curr.data);
        prev.next=curr.next;
    }

    public Node find_mid(Node head){
        Node slow=head;
        Node fast=head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;//return the mid node
    }

    public boolean check_palindrome(){
        if(head == null || head.next == null){
            return true;
        }
        //step=>1 find the mid
        Node midNode=find_mid(head);

        //step 2=> reverse the ssecond half
        Node prev=null;
        Node curr=midNode;
        Node next;

        while(curr != null){
            next = curr.next;
            curr.next = prev;
            prev= curr;
            curr = next;
        }

        //step 3=> traverse and find the equality of 1st and 2nd half
        Node left = head;//left half head which is the actual haed
        Node right = prev;//second half head which the last element 
        while(right != null){
            if(left.data != right.data){
                return false;
            }
            left = left.next;
            right = right.next;
        }
        return true;
    }

    public void print(){//O(n)
        if(head == null){
            System.out.println("LL is empty!");
            return;
        }
        Node temp=head;
        while(temp != null){
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
        System.out.println("null");
    }

    public static void main(String args[]){
        LinkedList ll =new LinkedList();//new object created in the name of ll
        ll.addfirst(2);
        ll.addlast(1);
        ll.addfirst(2);
        ll.addfirst(1);
        
        System.out.println(ll.check_palindrome());
        ll.print();       

    //how elements are created in order 2=>1=>3=>4 but looks like 1 2 3 4
        
    }
}
