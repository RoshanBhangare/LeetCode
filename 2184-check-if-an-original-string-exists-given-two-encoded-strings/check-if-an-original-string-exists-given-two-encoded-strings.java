class Solution {
    private String s1, s2;
    private int m, n;
    private Set<Long> visited = new HashSet<>();

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.m = s1.length();
        this.n = s2.length();
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == m && j == n) {
            return diff == 0;
        }

        // Pack (i, j, diff + 1000) into a single long key for memoization
        long key = (((long) i) << 32) | (((long) j) << 16) | (diff + 1000L);
        if (visited.contains(key)) {
            return false;
        }

        // 1. Expand digits in s1 (adds to diff)
        if (i < m && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < m && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + val)) {
                    return true;
                }
            }
        }
        // 2. Expand digits in s2 (subtracts from diff)
        else if (j < n && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < n && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - val)) {
                    return true;
                }
            }
        }
        // 3. s1 has extra wildcard length ahead of s2
        else if (diff > 0) {
            if (j < n && dfs(i, j + 1, diff - 1)) {
                return true;
            }
        }
        // 4. s2 has extra wildcard length ahead of s1
        else if (diff < 0) {
            if (i < m && dfs(i + 1, j, diff + 1)) {
                return true;
            }
        }
        // 5. Aligned on letters
        else {
            if (i < m && j < n && s1.charAt(i) == s2.charAt(j) && dfs(i + 1, j + 1, 0)) {
                return true;
            }
        }

        visited.add(key);
        return false;
    }
}