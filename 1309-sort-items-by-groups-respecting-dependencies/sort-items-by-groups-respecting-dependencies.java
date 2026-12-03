class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int nextGroupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = nextGroupId++;
            }
        }

        List<List<Integer>> itemGraph = new ArrayList<>(n);
        int[] itemInDegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        List<Set<Integer>> groupGraph = new ArrayList<>(nextGroupId);
        int[] groupInDegree = new int[nextGroupId];
        for (int g = 0; g < nextGroupId; g++) {
            groupGraph.add(new HashSet<>());
        }

        for (int curr = 0; curr < n; curr++) {
            int currGroup = group[curr];
            for (int prev : beforeItems.get(curr)) {
                itemGraph.get(prev).add(curr);
                itemInDegree[curr]++;

                int prevGroup = group[prev];
                if (prevGroup != currGroup && groupGraph.get(prevGroup).add(currGroup)) {
                    groupInDegree[currGroup]++;
                }
            }
        }

        List<Integer> sortedItems = topoSort(n, itemGraph, itemInDegree);
        if (sortedItems.size() < n) {
            return new int[0];
        }

        List<List<Integer>> setGraph = new ArrayList<>(nextGroupId);
        for (int g = 0; g < nextGroupId; g++) {
            setGraph.add(new ArrayList<>(groupGraph.get(g)));
        }
        List<Integer> sortedGroups = topoSort(nextGroupId, setGraph, groupInDegree);
        if (sortedGroups.size() < nextGroupId) {
            return new int[0];
        }

        Map<Integer, List<Integer>> groupedItems = new HashMap<>();
        for (int item : sortedItems) {
            groupedItems.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        int[] result = new int[n];
        int idx = 0;
        for (int g : sortedGroups) {
            List<Integer> bucket = groupedItems.get(g);
            if (bucket != null) {
                for (int item : bucket) {
                    result[idx++] = item;
                }
            }
        }
        return result;
    }

    private List<Integer> topoSort(int nodeCount, List<List<Integer>> adj, int[] inDegree) {
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < nodeCount; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>(nodeCount);
        while (!queue.isEmpty()) {
            int u = queue.poll();
            order.add(u);
            for (int v : adj.get(u)) {
                if (--inDegree[v] == 0) {
                    queue.offer(v);
                }
            }
        }
        return order;
    }
}