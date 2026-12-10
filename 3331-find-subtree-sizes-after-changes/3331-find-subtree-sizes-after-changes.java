
import java.util.*;

class Solution {
    public int[] findSubtreeSizes(int[] parent, String s) {
        int n = parent.length;

        List<Integer>[] adj = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            adj[i] = new ArrayList<>();
        }

        for (int i = 1; i < n; i++) {
            adj[parent[i]].add(i);
        }

        int[] newParent = new int[n];
        int[] last = new int[26];
        int[] previous = new int[n];
        int[] order = new int[n];

        Arrays.fill(last, -1);

        int[] stack = new int[2 * n];
        int top = 0;
        int idx = 0;

        stack[top++] = 0;

        while (top > 0) {
            int val = stack[--top];
            int node = val / 2;
            int ch = s.charAt(node) - 'a';

            if (val % 2 == 0) {
                previous[node] = last[ch];

                newParent[node] = last[ch] != -1
                        ? last[ch] : parent[node];

                last[ch] = node;
                order[idx++] = node;

                stack[top++] = node * 2 + 1;

                for (int child : adj[node]) {
                    stack[top++] = child * 2;
                }
            } else {
                last[ch] = previous[node];
            }
        }

        int[] ans = new int[n];
        Arrays.fill(ans, 1);

        for (int i = n - 1; i > 0; i--) {
            int node = order[i];
            ans[newParent[node]] += ans[node];
        }

        return ans;
    }
}
