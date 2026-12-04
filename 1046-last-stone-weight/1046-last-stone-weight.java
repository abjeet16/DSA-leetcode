class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> q = new PriorityQueue<>((a,b)->Integer.compare(b,a));
        for(int i : stones)q.offer(i);
        while(q.size()>1){
            int s1 = q.poll();
            int s2 = q.poll();
            if(s1!=s2){
                q.offer(s1-s2);
            }
        }
        return q.size()==0?0:q.poll();
    }
}