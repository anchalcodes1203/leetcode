
class Solution {
    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Stack<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>();

        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];

            graph.putIfAbsent(u, new Stack<>());
            graph.get(u).push(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        Stack<Integer> st = new Stack<>();
        List<Integer> path = new ArrayList<>();

        st.push(start);

        while (!st.isEmpty()) {
            int node = st.peek();

            if (graph.containsKey(node) && !graph.get(node).isEmpty()) {
                st.push(graph.get(node).pop());
            } else {
                path.add(st.pop());
            }
        }

        int[][] ans = new int[pairs.length][2];

        int index = 0;

        for (int i = path.size() - 1; i > 0; i--) {
            ans[index][0] = path.get(i);
            ans[index][1] = path.get(i - 1);
            index++;
        }

        return ans;
    }
}
