class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int del = 0;
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }
        Arrays.sort(freq);
        for (int i = 0; i < 26 - k; i++) {
            del += freq[i];
        }
        return del;
    }
}