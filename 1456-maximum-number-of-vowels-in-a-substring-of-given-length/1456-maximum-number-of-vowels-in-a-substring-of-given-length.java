
class Solution {
    public int maxVowels(String s, int k) {
        int windowLeft = 0;
        int vowelsCount = 0;
        int maxVowelsCount = 0;
        for (int windowRight = 0; windowRight < s.length(); windowRight++) {
            char ch = s.charAt(windowRight);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                vowelsCount++;
            }
            if (windowRight - windowLeft + 1 > k) {
                char prev = s.charAt(windowLeft);
                if (prev == 'a' || prev == 'e' || prev == 'i' || prev == 'o' || prev == 'u') {
                    vowelsCount--;
                }
                windowLeft++;
            }
            maxVowelsCount = Math.max(vowelsCount, maxVowelsCount);
        }
        return maxVowelsCount;
    }
}
