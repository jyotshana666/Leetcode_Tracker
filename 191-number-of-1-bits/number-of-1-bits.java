class Solution {
    public int hammingWeight(int n) {
        int num = n, count = 0;

        while(num > 0) {
            num = num & (num - 1);
            count++;
        }
        return count;
    }
}