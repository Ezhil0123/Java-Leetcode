class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) return false;
        int norep = 0;
        int rep = 0;
        for (int i = 0; i < m; i++) {
            if (rep < n && s.charAt(rep) == t.charAt(i)) {
                rep++;
            }
            rep = Math.max(rep, norep + 1);
            if (norep < n && s.charAt(norep) == t.charAt(i)) {
                norep++;
            }
            if (rep == n) return true;
        }
        return rep == n;
    }
}