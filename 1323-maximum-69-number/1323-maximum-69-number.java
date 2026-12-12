class Solution {
    public int maximum69Number (int num) {
        int n = num;
        int placeValue = 1;
        int addValue = 0;

        while (n > 0) {
            int d = n % 10;
            
            if (d == 6) {
                addValue = 3 * placeValue;
            }
            
            n /= 10;
            placeValue *= 10;
        }

        return num + addValue;
    }
}
