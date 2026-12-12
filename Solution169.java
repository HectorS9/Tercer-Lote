class Solution169 {
    public int majorityElement(int[] nums) {

    for (int i=0; i<nums.length;i++){
        int contador=0;

        for (int j=0;j<nums.length;j++){
            if (nums[i]==nums[j]){
                contador++;
            }
        }
        if (contador>nums.length/2){
            return nums[i];
        }
    }    
    return -1;
    }
}