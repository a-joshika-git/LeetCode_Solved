class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }
        int[] earliestEnd = new int[n];
        int tPtr = 0;
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            while (tPtr < m && t.charAt(tPtr) != c) {
                tPtr++;
            }
            if (tPtr < m) {
                earliestEnd[i] = tPtr;
                tPtr++;
            } else {
                earliestEnd[i] = m;
            }
        }

        // Already a subsequence with 0 replacements
        if (earliestEnd[n - 1] < m) {
            return true;
        }

        // latestStart[i]: largest index in t where s[i..n-1] can start matching
        int[] latestStart = new int[n];
        int rPtr = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            char c = s.charAt(i);
            while (rPtr >= 0 && t.charAt(rPtr) != c) {
                rPtr--;
            }
            if (rPtr >= 0) {
                latestStart[i] = rPtr;
                rPtr--;
            } else {
                latestStart[i] = -1;
            }
        }
        for (int i = 0; i < n; i++) {
            int prevPos = (i == 0) ? -1 : earliestEnd[i - 1];
            int nextPos = (i == n - 1) ? m : latestStart[i + 1];
            if (prevPos + 1 < nextPos) {
                return true;
            }
        }

        return false;
    }
}