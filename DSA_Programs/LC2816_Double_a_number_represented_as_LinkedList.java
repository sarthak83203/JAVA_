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
import java.util.*;
class Solution {


     //=========== Amazon,Google OA Questions===========//
     //isme ye Appraoch he ki 
     //Ek dummy linkedList me dal diya copy leke dono head ka
     //then reverse kiya kyuki addition reversily karna he 
     //then taken carry and added all the numbers and stored in dummy Linkedlist
     //then dummy Linkedlist ko reverse kar diya
     


    public ListNode doubleIt(ListNode head) {
        ListNode curr1=head;
        ListNode dummy1=new ListNode(0);
        ListNode trav1=dummy1;
        while(curr1!=null){
           trav1.next = new ListNode(curr1.val);//baas ek mistake hue thi ki mene likha tha trav1.next=curr1 mujhe dummy banana he to
           //mujhe new node banana padega
           //kyuki nahi banaya to both the list will point to same address/reference
            trav1=trav1.next;
            curr1=curr1.next;
        }

        ListNode curr2=head;
        ListNode dummy2=new ListNode(0);
        ListNode trav2=dummy2;
        while(curr2!=null){
            trav2.next = new ListNode(curr2.val);
            trav2=trav2.next;
            curr2=curr2.next;
        }
        //now Dummy1 is mine new Linkedlist_1 and Dummy2 is mine second LinkedList_2

        ListNode head1=dummy1.next;
        ListNode head2=dummy2.next;

        //now i will reverse this two linkedlist
        ListNode prev1=null;
        ListNode cur1=head1;
        ListNode next;
        while(cur1!=null){
            next=cur1.next;
            cur1.next=prev1;
            prev1=cur1;
            cur1=next;
        }

        //now the second Linkedlist will get reverse
        ListNode prev2=null;
        ListNode cur2=head2;
        ListNode next1;
        while(cur2!=null){
            next1=cur2.next;
            cur2.next=prev2;
            prev2=cur2;
            cur2=next1;
        }

        ListNode dum=new ListNode(0);
        ListNode tr=dum;
        int carry=0;
        while(prev1!=null || prev2!=null || carry!=0){
            int digit1;
            int digit2;
            if(prev1!=null){
                digit1=prev1.val;

            }else{
                digit1=0;
            }

            if(prev2!=null){
                digit2=prev2.val;
            }else{
                digit2=0;
            }

            int sum=digit1+digit2+carry;
            int digit=sum%10;
            carry=sum/10;
            ListNode newNode=new ListNode(digit);//digit directly node nahi hoga
            tr.next=newNode;
            tr=tr.next;

            if(prev1!=null){
                prev1=prev1.next;
            }
            if(prev2!=null){
                prev2=prev2.next;
            }

        }
        return reverse(dum.next);


        
        
    }
    public ListNode reverse(ListNode head){
        ListNode prev=null;
        ListNode curr=head;
        ListNode next;
        while(curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        return prev;
    }
}