import java.util.*;

class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        DSU dsu = new DSU(n);

        for (List<Integer> pair : pairs) {
            dsu.union(pair.get(0), pair.get(1));
        }

        // Map component root -> list of indices in that component
        Map<Integer, List<Integer>> indexGroups = new HashMap<>();
        // Map component root -> list of characters in that component
        Map<Integer, List<Character>> charGroups = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = dsu.find(i);
            indexGroups.computeIfAbsent(root, k -> new ArrayList<>()).add(i);
            charGroups.computeIfAbsent(root, k -> new ArrayList<>()).add(s.charAt(i));
        }

        char[] result = new char[n];
        for (int root : indexGroups.keySet()) {
            List<Integer> indices = indexGroups.get(root);
            List<Character> chars = charGroups.get(root);
            Collections.sort(chars);

            for (int i = 0; i < indices.size(); i++) {
                result[indices.get(i)] = chars.get(i);
            }
        }

        return new String(result);
    }

    private static class DSU {
        private final int[] parent;
        private final int[] rank;

        DSU(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        void union(int a, int b) {
            int rootA = find(a);
            int rootB = find(b);
            if (rootA == rootB) return;

            if (rank[rootA] < rank[rootB]) {
                parent[rootA] = rootB;
            } else if (rank[rootA] > rank[rootB]) {
                parent[rootB] = rootA;
            } else {
                parent[rootB] = rootA;
                rank[rootA]++;
            }
        }
    }
}