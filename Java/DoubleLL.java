public class DoubleLL{
    public class Node{
        int data;
        Node next;
        Node prev;

        public Node(int data){
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    public static Node head;
    public static Node tail;
    public static int size;

    public void addFirst(int value){
        Node newNode = new Node(value);
        size++;

        if(head == null){
            head = tail = newNode;
            return;
        }

        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }

    public int removeFirst(){
        if(head == null){
            System.out.print("empty");
            return Integer.MIN_VALUE;
        }

        if(size == 1){
            int value =head.data;
            head = tail = null;
            size--;
            return value;
        }

        int value = head.data;
        head = head.next;
        head.prev = null;
        size--;

        return value;
    }

    public void addLast(int value){
        Node newNode = new Node(value);

        if(head == null){
            head = tail = newNode;
            size++;
            return ;
        }

        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
        size++;
    }

    public int removeLast(){
        if(head == null){
            System.out.print("empty");
            return Integer.MIN_VALUE;
        }

        int value = tail.data;
        tail = tail.prev;
        tail.next = null;
        size--;
        
        return value;
    }

    public void reverse(){
        Node curr = head;
        Node prev = null;
        Node next;

        while(curr != null){
            next = curr.next;
            curr.next = prev;
            curr.prev = next;
            prev = curr;
            curr = next;
        }
        head = prev;//at this point curr=>null and prev=>last element which is head
    }

    public void print(){
        Node temp = head;

        System.out.print("NULL->");
        while(temp != null){
            System.out.print(temp.data+" <-> ");
            temp =temp.next;
        }
        System.out.print("NULL\n");
    }


    public static void main(String args[]){
        DoubleLL dll = new DoubleLL();

        dll.addFirst(3);
        dll.addFirst(2);
        dll.addFirst(1);
        // System.out.print(dll.removeFirst()+"\n");
        // dll.addLast(4);
        // System.out.print(dll.removeLast()+"\n");

        // dll.print();
        // System.out.print(dll.size);

        dll.reverse();
        dll.print();

    }
}