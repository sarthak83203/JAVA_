import java.util.*;
class KthLargest {

        //=============== Tinder,Adobe,Wells Fargo,SalesForce,Goldmann Sachs and many more Company's OA Questions//

    PriorityQueue<Integer> pq;//ye apne aap sorting karta he
    static int k;

    public KthLargest(int k, int[] nums) {//iski K is value global value as a use ki he
        this.k=k;
        pq=new PriorityQueue<>();
        for(int i:nums){
            pq.add(i);
            if(pq.size()>k){
                pq.poll();
            }
        }  
    }
    
    public int add(int val) {
      pq.add(val);
      if(pq.size()>k){
        pq.poll();
      }
      return pq.peek();
        
    }
}

/**
 * Your KthLargest object will be instantiated and called as such:
 * KthLargest obj = new KthLargest(k, nums);
 * int param_1 = obj.add(val);
 */