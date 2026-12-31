class Solution {
    public List<Integer> findValidElements(int[] nums) {
        int n = nums.length;
        ArrayList<Integer> res = new ArrayList<>();
        if(n==1){
            res.add(nums[0]);
            return res;
        }
        int maxLeft[] = new int[n];
        maxLeft[0] = nums[0];
        for(int i = 1; i < n; i++){
            maxLeft[i] = Math.max(maxLeft[i-1], nums[i]);
        }
        int maxRight[] = new int[n];
        maxRight[n-1] = nums[n-1];
        for(int i = n-2; i >= 0; i--){
            maxRight[i] = Math.max(maxRight[i+1], nums[i]);
        }
        
        res.add(nums[0]);
        for(int i = 1; i < n-1; i++){
            if(nums[i] > maxLeft[i-1] || nums[i] > maxRight[i+1]){
                res.add(nums[i]);
            }
        }
        res.add(nums[n-1]);
        return res;
    }
}