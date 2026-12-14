class Solution {
    public int[] twoSum(int[] nums, int target) {
            HashMap<Integer, Integer> hash = new HashMap<>();
            int arr[] = new int[2];
            for(int i = 0 ; i<nums.length ; i++){
                hash.put(nums[i],i);
            }
            for(int i = 0 ; i<nums.length ; i++){
                 int rem = target - nums[i];
                 int ans = hash.getOrDefault(rem,0);
                if(ans!=0 && ans!=i){
                    arr[0] = i;
                    arr[1] = ans;
                    return  arr;
                }
            }
            return arr;
    }
}