class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[][] numWithInx = new int[nums.length][2];
        for (int i = 0; i < nums.length; i++) {
            numWithInx[i][0] = nums[i];
            numWithInx[i][1] = i;
        }
        Arrays.sort(numWithInx, Comparator.comparingInt(a -> a[0]));

        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int sum = numWithInx[left][0] + numWithInx[right][0];
            if (sum == target) {
                return new int[] { numWithInx[left][1], numWithInx[right][1] };
            } else if (sum > target) {
                right--;
            } else {
                left++;
            }
        }
        return new int[] { -1, -1 };
    }
}