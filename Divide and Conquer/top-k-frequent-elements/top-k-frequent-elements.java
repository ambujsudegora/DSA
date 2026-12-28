class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> mp = new HashMap<>();

        for (var it : nums) {
            mp.put(it, mp.getOrDefault(it, 0) + 1);
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> Integer.compare(mp.get(b), mp.get(a)));

        int ans[] = new int[k];
        int i = 0;
        for(var it:mp.entrySet()){
            pq.add(it.getKey());
        }
        while (i<k) {
            ans[i++] = pq.poll();
        }

        return ans;
    }
}
