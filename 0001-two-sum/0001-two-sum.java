class Solution {
    public int[] twoSum(int[] nums, int target) {
        // for(int i =0 ; i < nums.length;i++){
        //     for(int j = i+1 ; j <nums.length; j++){
                    
        //         int total = nums[i] + nums[j];
                
        //         if(total == target){
        //             return new int[]{i,j};
        //         }
        //     }
        // }

        HashMap<Integer,Integer> mmm = new HashMap<>();
        

        for(int i=0; i < nums.length;i++){

            int com = target - nums[i];
            
            if(mmm.containsKey(com)){
                return new int[]{i,mmm.get(com)};
                
            }else{
                mmm.put(nums[i],i);
            }


        }
        
     return null;
    }
}