import java.util.*;

class Solution {
    private int[] roots;

    private int find(int i) {
        while (roots[i] != i) {
            roots[i] = roots[roots[i]];
            i = roots[i];
        }

        return i;
    }

    private void union(int a, int b) {
        int pa = find(a);
        int pb = find(b);

        if (pa != pb) {
            roots[pb] = pa;
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        roots = new int[n];

        for (int i = 0; i < n; i++) {
            roots[i] = i;
        }

        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        Map<Integer, List<Character>> word_map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int key = find(i);

            word_map.computeIfAbsent(key, k -> new ArrayList<>())
                    .add(s.charAt(i));
        }

        for (List<Character> chars : word_map.values()) {
            chars.sort(Collections.reverseOrder());
        }

        StringBuilder res = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int key = find(i);
            List<Character> chars = word_map.get(key);
            
            res.append(chars.remove(chars.size() - 1));
        }

        return res.toString();
    }
}