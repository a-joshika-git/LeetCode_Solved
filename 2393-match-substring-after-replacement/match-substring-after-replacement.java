class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] canMap = new boolean[128][128];

        // A character can always stay as itself
        for (int c = 0; c < 128; c++) {
            canMap[c][c] = true;
        }

        // Record allowed one-way replacements: old -> new
        for (char[] pair : mappings) {
            canMap[pair[0]][pair[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        for (int i = 0; i <= n - m; i++) {
            boolean matches = true;
            for (int j = 0; j < m; j++) {
                char from = sub.charAt(j);
                char to = s.charAt(i + j);
                if (!canMap[from][to]) {
                    matches = false;
                    break;
                }
            }
            if (matches) {
                return true;
            }
        }

        return false;
    }
}