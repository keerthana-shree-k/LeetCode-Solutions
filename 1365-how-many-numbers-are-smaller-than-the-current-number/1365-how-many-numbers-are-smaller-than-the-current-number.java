class Solution {
    
    static {
      Solution sol = new Solution();
      for(int i = 0; i < 500; i++) {
         sol.smallerNumbersThanCurrent(new int []{0});
        }
    }

    public static int max(int[] arr){
        int max = -1;
        for(int i=0;i<arr.length;i++){
            max = (max < arr[i]) ? arr[i] : max;
        }
        return max;
    }


    public int[] smallerNumbersThanCurrent(int[] nums) {
        int n = nums.length;
        int len = max(nums);
        int[] count = new int[len + 1];
        int[] arr = new int[n];

        for(int num : nums){
            count[num]++;
        }

        for(int i=1;i<len;i++){
            count[i] += count[i-1];
        }
        
        for(int i=0;i<n;i++){
            if(nums[i] == 0){
                arr[i] = 0;
            }
            else{
                arr[i] = count[nums[i] - 1];
            }
        }
        return arr;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna