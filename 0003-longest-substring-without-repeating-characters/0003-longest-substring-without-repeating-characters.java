class Solution {
    public int lengthOfLongestSubstring(String s) {
        int windowLeft = 0;
        int uniqueWindowCount = 0;
        int maxUniqueCount = 0;
        HashSet<Character> hs = new HashSet<>();
        for(int windowRight = 0; windowRight < s.length(); windowRight++) 
        {
            char readChar = s.charAt(windowRight);
            while(hs.contains(readChar))
            {
                hs.remove(s.charAt(windowLeft));
                windowLeft++;
            }
            hs.add(readChar);
            uniqueWindowCount = windowRight - windowLeft + 1;
            maxUniqueCount = Math.max(uniqueWindowCount, maxUniqueCount);
        }
        return maxUniqueCount;
    }
}