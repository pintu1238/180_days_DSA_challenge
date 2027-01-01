class Solution {
public:
    int majorityElement(vector<int>& nums) {
        int n = nums.size();

        int maj = 0;
        int ele = 0;

        for(int i = 0; i < n; i++) {

            if(maj == 0) {
                ele = nums[i];
            }

            if(nums[i] == ele) {
                maj++;
            }
            else {
                maj--;
            }
        }

        return ele;
        
    }
};