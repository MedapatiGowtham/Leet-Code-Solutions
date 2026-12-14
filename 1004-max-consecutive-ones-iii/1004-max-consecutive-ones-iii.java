class Solution {
    public int longestOnes(int[] nums, int k) {
        int windowLeft = 0;
        int windowOnesCount = 0;
        int utilizedZeroes = 0;
        int maxOnesCount = 0;
        for(int windowRight = 0; windowRight < nums.length; windowRight++) {
            int readEle = nums[windowRight];
            if(readEle == 0) {
                utilizedZeroes++;
            }
            while(utilizedZeroes > k) {
                if(nums[windowLeft] == 0) {
                    utilizedZeroes--;
                }
                windowLeft++;
            }
            windowOnesCount = windowRight - windowLeft + 1;
            maxOnesCount = Math.max(maxOnesCount, windowOnesCount);
        }
        return maxOnesCount;        
    }
}