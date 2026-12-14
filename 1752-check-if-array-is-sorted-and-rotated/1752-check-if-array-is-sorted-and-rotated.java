class Solution {
    public boolean check(int[] nums) {
        int n=nums.length;
        int count=0;

        for(int i=1; i<n; i++){
            if(nums[i-1] > nums[i])
            {
                count++;
            }
            
        }
        if(nums[n-1]>nums[0]){
            count++;
        }
        if(count <= 1){
            return true;
        }
        return false;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna