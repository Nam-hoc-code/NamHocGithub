package javaBasic;

public class Linked_List {
    class Node {
        int value;
        Node next;

    public Node (int value) {
        this.value = value;
        this.next = null;
        }        
    }

    class singlyLinked_List {
        Node head;
        public void Add(int value){
            Node newNode  = new Node(value);

            if (head == null){
                head = newNode;
            }
            else {
                Node temp = head;
                while (temp.next != null){
                    temp = temp.next;
                }
                temp.next = newNode;
            }
        }

        public void addBeginning(int value){
            Node newNode = new Node(value);
                newNode.next = head;
                head = newNode;
        }

        public void addEnd(int value){
            Node newNode = new Node(value);
            if (head == null){
                head = newNode;
            }
            else{
                Node temp = head;
                while (temp.next != null){
                    temp = temp.next;
                }
                temp.next = newNode;
            }
        }

        public void addMid(int value, int node_find ){
            Node newNode = new Node(value);
            Node temp = head;

            if (temp == null){
                head =  newNode;
            }
            else{
                while (temp != null && temp.value != node_find){
                    temp = temp.next;
                }
                if (temp.next == null){
                    System.out.println("Not found");
                }
                
                newNode.next = temp.next; // newNode = 40;   10 (temp) -> 20 (temp.next) ; newNode.next = temp.next : 10  40 -> 20
                temp.next = newNode; //  temp.next = newNode : 10 -> 40 -> 20

            }
        }


    }

}


