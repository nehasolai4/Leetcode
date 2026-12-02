
class Solution {
    int find(int parent[], int x) {
        if (parent[x] != x)
            parent[x] = find(parent, parent[x]);
        return parent[x];
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        int n = s.length();
        int parent[] = new int[n];

        for (int i = 0; i < n; i++)
            parent[i] = i;

        for (List<Integer> lst : pairs) {
            int a = find(parent, lst.get(0));
            int b = find(parent, lst.get(1));

            parent[a] = b;
        }

        HashMap<Integer, ArrayList<Character>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(parent, i);

            map.putIfAbsent(root, new ArrayList<>());
            map.get(root).add(s.charAt(i));
        }


        for (ArrayList<Character> lst : map.values()) {
            Collections.sort(lst);
        }

        char dup[] = new char[n];

        for (int i = 0; i < n; i++) {
            int root = find(parent, i);
            ArrayList<Character> lst = map.get(root);

            dup[i] = lst.remove(0);
        }

        return new String(dup);
    }
}
