class Solution {
    public int maxIceCream(int[] costs, int coins) {
        int iceCreamsCount = 0;
        Arrays.sort(costs);
        for(int i : costs) {
            if(coins >= i) {
                iceCreamsCount++;
                coins = coins-i;
            }
        }
        return iceCreamsCount;
    }
}