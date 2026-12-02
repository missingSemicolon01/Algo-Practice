class Solution {
    public static void main(String[] args) {
        int[] nums={1, 2, 2, 3, 2};
        Solution solution = new Solution();
        int result = solution.majorityElement(nums);
        System.out.println(result);


    }    
    public int majorityElement(int[] nums) {
        int counter=0;
        int candidate=nums[0];
        for (int num : nums){
            if (counter==0){
                candidate=num;
                counter++;
            }
            else {
                if(num!=candidate){
                counter--;
            }
            else counter++;

            }
        }
        return candidate;
    }
}