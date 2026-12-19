class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder current = new StringBuilder();

        for (String word : words) {
            current.append(word);

            if (current.length() > s.length()) {
                return false;
            }
            if (current.length() == s.length()) {
                return current.toString().equals(s);
            }
            if (!s.startsWith(current.toString())) {
                return false;
            }
        }

        return false;
    }
}