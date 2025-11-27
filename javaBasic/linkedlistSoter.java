    package javaBasic;

    public class linkedlistSoter {
        int value; // giá trị
        linkedlistSoter next; // tại linkedlistSoter <-- tại sao là linkedlistSoter.next mà ko phải cái khác ý nghiawx của nó.

        public linkedlistSoter(){}
        public linkedlistSoter(int value){
            this.value = value;
        }
        public linkedlistSoter(int value, linkedlistSoter next){
            this.value = value;
            this.next = next;
        }

        linkedlistSoter head; //
        linkedlistSoter dummy; //
        
        // create linkedlist

        public void addEnd(int value) {
            linkedlistSoter newNode = new linkedlistSoter(value);
            linkedlistSoter temp = head;
            if (temp == null){
                head = newNode;
                return;
            }

            while (temp.next != null){
                temp = temp.next;
            }
            temp.next = newNode;

        }

        public void print(){
            linkedlistSoter temp = head;
            System.out.println(" head -->");
            while (temp != null){
                System.out.println(temp.value + " --> ");
                temp = temp.next;
            }
            System.out.println(" null");
        }

        // soter linkedlist

        public void LLSoter(linkedlistSoter list1,linkedlistSoter list2){  // LLSoter : linkedlistSoter
            // process input
            linkedlistSoter dummy = new linkedlistSoter(0);
            linkedlistSoter current = dummy;
            
            while (list1 != null && list2 != null){
                if (list1.value <= list2.value){
                    current.next = list1;
                    list1 = list1.next;
                }
                else{
                    current.next = list2;
                    list2 = list2.next;
                }
            }

            if (list1 != null){
                current.next = list1;
            }
            else {
                current.next = list2;
            }

            System.out.println(); 
    
        }

    }
