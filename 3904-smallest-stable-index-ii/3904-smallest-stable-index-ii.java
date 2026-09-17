class Solution {
    public int firstStableIndex(int[] nums, int k) {
        int n = nums.length;
        int[] mxx = new int[n];
        int max = nums[0];
        for(int i=0; i<n; i++){
            max = Math.max(nums[i], max);
            mxx[i] = max;
        }
        int min = nums[n-1];
        int idx = -1;
        // System.out.println(Arrays.toString(mxx));

        for(int i = n-1; i>=0; i--){
            min = Math.min(min, nums[i]);
            mxx[i] = mxx[i] - min;
            if(k >= mxx[i]){
                idx = i;
                // System.out.println(mxx[i]+" - "+ idx);
            }
        }
        // System.out.println(Arrays.toString(mxx));
        return idx;
    }
}