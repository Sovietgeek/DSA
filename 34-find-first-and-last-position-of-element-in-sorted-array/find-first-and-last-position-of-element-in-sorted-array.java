class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first = findFirst(nums, target);
        int last = findFirst(nums, target + 1) - 1;

        // Check karein ki target array mein sach mein hai ya nahi
        if (first <= last) {
            return new int[]{first, last};
        }
        
        return new int[]{-1, -1};
    }

    // Yeh simple binary search target ka pehla index return karta hai
    private int findFirst(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        int ans = nums.length;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] >= target) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return ans;
    }
}