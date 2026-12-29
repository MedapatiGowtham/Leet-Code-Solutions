class Solution {
    public long pickGifts(int[] gifts, int k) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<Integer>(Collections.reverseOrder());
        for(int i : gifts) {
            maxHeap.add(i);
        }
        for(int i = 0; i < k; i++) {
            maxHeap.add((int)Math.sqrt(maxHeap.poll()));
        }
        long totalSum = 0;
        while(!maxHeap.isEmpty()) {
            totalSum = totalSum + maxHeap.poll();
        }
        return totalSum;
    }
}