class Solution {
    public long appealSum(String s) {
        int[] lastPos = new int[26];
        java.util.Arrays.fill(lastPos, -1);

        long currentAppeal = 0;
        long totalAppeal = 0;

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            currentAppeal += i - lastPos[c];
            totalAppeal += currentAppeal;
            lastPos[c] = i;
        }

        return totalAppeal;
    }
}