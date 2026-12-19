class Solution {
    public List<List<Integer>> permute(int[] arr) {
        List<List<Integer>> all = new ArrayList<>();
        build(arr, new boolean[arr.length], new ArrayList<>(), all);
        return all;
    }
    private void build(int[] arr, boolean[] seen, List<Integer> cur, List<List<Integer>> all) {
        if (cur.size() == arr.length) { all.add(new ArrayList<>(cur)); return; }
        for (int k = 0; k < arr.length; k++) {
            if (!seen[k]) {
                seen[k] = true; cur.add(arr[k]);
                build(arr, seen, cur, all);
                cur.remove(cur.size() - 1); seen[k] = false;
            }
        }
    }
}
