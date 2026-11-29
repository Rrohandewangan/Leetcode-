class Solution {
    public int findMirrorException(int[] nums) {
        int n = nums.length;
        
        for(int i=0; i<n; i++) {
            int num = 0;
            int temp = nums[i];
            boolean mExp = true;
            while(temp > 0) {
                int ld = temp % 10;
                  num =  num * 10 + ld;
                  temp /= 10;
            }
            for(int it : nums) {
                if(num == it) {
                   mExp = false;
                   break;
                }
            }
            if(mExp) return nums[i];
        }
        return -1;
    }
}