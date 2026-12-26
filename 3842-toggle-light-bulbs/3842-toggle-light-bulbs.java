class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] bulb = new int[101];
        List<Integer> list = new ArrayList<>();

        for (int b : bulbs) {
            bulb[b] ^= 1;
        }

        for (int i = 1; i <= 100; i++) {
            if (bulb[i] == 1) {
                list.add(i);
            }
        }

        return list;
    }
}