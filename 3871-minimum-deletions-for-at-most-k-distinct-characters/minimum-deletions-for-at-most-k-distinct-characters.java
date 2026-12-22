class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        int distinct = 0;
        for (int f : freq) {
            if (f > 0) {
                distinct++;
            }
        }

        if (distinct <= k) {
            return 0;
        }

        Arrays.sort(freq);
        int deletions = 0;
        int toRemove = distinct - k;

        for (int i = 0; i < freq.length && toRemove > 0; i++) {
            if (freq[i] > 0) {
                deletions += freq[i];
                toRemove--;
            }
        }

        return deletions;
    }
}