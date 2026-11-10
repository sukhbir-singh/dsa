import java.util.Arrays;

// leetcode explanation is good
// thought process is important like how did you come up with sliding window approach for solving this problem
// Now that nums is sorted, consider the first element to the left of target as smaller. As smaller is the 
// closest element to target, we want to increment it to equal target. This will cost us target - smaller 
// operations. Now, consider the next element to the left as smaller2. Now this is the element closest to target, 
// so we increment it using target - smaller2 operations. We continue this process until we run out of operations.
class Solution {
    public int maxFrequency(int[] nums, int k) {
        Arrays.sort(nums);

        int l=0, r=0;
        long total = 0;
        int maxLen = 0;

        // one iteration is for checking one target value. trying to make all elements equal to last element of window
        while (r < nums.length) {
            total += nums[r];

            // it is saying that while our window is invalid, we need to shrink it from the left
            // note: convert to long to avoid overflow - important!
            while ((long)nums[r] * (r-l+1) > total + k) {
                total -= nums[l];
                l++;
            }

            maxLen = Math.max(maxLen, r - l + 1);
            r++;
        }
        return maxLen;
    }
}

// another way of implementing it
class Solution2 {
    public int maxFrequency(int[] nums, int k) {
        Arrays.sort(nums);
        int left = 0;
        int ans = 0;
        long curr = 0;
        
        for (int right = 0; right < nums.length; right++) {
            long target = nums[right];
            curr += target;
            
            while ((right - left + 1) * target - curr > k) {
                curr -= nums[left];
                left++;
            }
            
            ans = Math.max(ans, right - left + 1);
        }
        
        return ans;
    }
}