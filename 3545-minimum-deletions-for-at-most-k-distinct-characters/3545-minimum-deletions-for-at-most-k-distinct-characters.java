class Solution {
    public int minDeletion(String s, int k) {
        Map<Character, Integer> map = new HashMap<>();

        for(char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int remove = map.size() - k;
        if (remove <= 0) {
            return 0;
        }

        List<Integer> freqs = new ArrayList<>(map.values());
        Collections.sort(freqs);

        int deletions = 0;
        for (int i = 0; i < remove; i++) {
            deletions += freqs.get(i);
        }

        return deletions;

    }
}