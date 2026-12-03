class Solution {
    public int[] sortItems(int n, int m, int[] group,
                          List<List<Integer>> beforeItems) {

        int total = m;

        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = total++;
            }
        }

        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[total];

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[total];

        for (int i = 0; i < n; i++)
            itemGraph[i] = new ArrayList<>();

        for (int i = 0; i < total; i++)
            groupGraph[i] = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {

                itemGraph[prev].add(i);
                itemIndegree[i]++;

                if (group[prev] != group[i]) {
                    groupGraph[group[prev]].add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        List<Integer> items = topo(itemGraph, itemIndegree);
        List<Integer> groups = topo(groupGraph, groupIndegree);

        if (items.size() != n || groups.size() != total)
            return new int[0];

        List<Integer>[] groupedItems = new ArrayList[total];

        for (int i = 0; i < total; i++)
            groupedItems[i] = new ArrayList<>();

        for (int item : items)
            groupedItems[group[item]].add(item);

        int[] ans = new int[n];
        int index = 0;

        for (int g : groups) {
            for (int item : groupedItems[g]) {
                ans[index++] = item;
            }
        }

        return ans;
    }

    List<Integer> topo(List<Integer>[] graph, int[] indegree) {

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0)
                q.offer(i);
        }

        List<Integer> result = new ArrayList<>();

        while (!q.isEmpty()) {
            int node = q.poll();
            result.add(node);

            for (int next : graph[node]) {
                indegree[next]--;

                if (indegree[next] == 0)
                    q.offer(next);
            }
        }

        return result;
    }
}