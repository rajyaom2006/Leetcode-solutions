class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                // Prioritize placing a bucket to the right (i + 1)
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    buckets++;
                    // Skip i + 1 (bucket) and i + 2 (already fed if it's a hamster)
                    i += 2;
                } 
                // Otherwise, place a bucket to the left (i - 1)
                else if (i > 0 && hamsters.charAt(i - 1) == '.') {
                    buckets++;
                } 
                // Neither neighbor is empty; impossible to feed this hamster
                else {
                    return -1;
                }
            }
        }

        return buckets;
    }
}
