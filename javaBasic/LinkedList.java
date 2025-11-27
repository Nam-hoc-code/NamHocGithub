package javaBasic;
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
import java.util.Scanner;
public class LinkedList {
    int value;
    LinkedList next;

    public LinkedList(){}

    public LinkedList(int value){
        this.value = value;
    }

    public LinkedList(int value,LinkedList next){
        this.value = value;
        this.next = next;
    }
    
    LinkedList head; // Tạo head    

    public void addBeginning(int value){
        LinkedList newNode = new LinkedList(value);

        if (head == null){
            head = newNode;
        } 
        else {
            newNode.next = head;
            head = newNode;
        }
    }

    public void addMid(int value, int findValue){
        LinkedList newNode = new LinkedList(value);
        LinkedList temp = head;
        if (temp == null){
            head = newNode;
            return;
        }

        while(temp.next != null && temp.value != findValue){
            temp = temp.next;
        }
    

        if (temp.next == null){
            System.out.println("not found");
            return;
        }
    
        newNode.next = temp.next;
        temp.next = newNode;

    }

    public void addEnd(int value){
        LinkedList newNode = new LinkedList(value);
        LinkedList temp = head;

        if (head == null){
            head = newNode;
            return;
        }

        while (temp.next != null){
            temp = temp.next;
        }

        temp.next = newNode;
    }
    
    public void soterLinkedList(LinkedList list1, LinkedList list2 ){
        // Xử lý đầu vào 
        if (list1 == null && list2 == null){
            return;
        }
        else if (list1 == null && list2 != null){
            list2.Print();
            return; 
        }
        else if (list1 != null && list2 == null){
            list1.Print();
            return;
        }

        LinkedList list3 = new LinkedList();

        LinkedList fakeLL;
        LinkedList temp = fakeLL;
        

         


    }
    
    public void Print(){
        LinkedList temp = head;
        while (temp != null){
            System.out.print(temp.value + " --> ");
            temp = temp.next;
        }
        System.out.print(" null");

    }    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        LinkedList list1 = new LinkedList();
        System.err.println("Enter value length list :");
        int n = sc.nextInt();

        for (int i = 0; i < n; i ++ ){
            System.out.println("Enter value node : ");
            int value = sc.nextInt();
            list1.addEnd(value);
        }

        list1.Print();

        LinkedList list2 = new LinkedList();

        for (int i = 0; i < n; i ++ ){
            
            int value = sc.nextInt();
            list1.addEnd(value);
        }

        

        
    }
}

