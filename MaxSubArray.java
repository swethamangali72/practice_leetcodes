public class MaxSubArray {
    public int maxSubArray(int[] nums){
        int cursum=0;
        int maxsum=nums[0];
        for(int i=0;i<nums.length;i++){
            if(cursum<0){
            cursum=0;
        }
        cursum=cursum+nums[i];
        maxsum=Math.max(cursum,maxsum);
        }
        return maxsum;
    }
    public static void main(String[] args){
        int[] nums={-2,1,-1,4,5,2,1,-5,4};
        MaxSubArray ms=new MaxSubArray();
        int result=ms.maxSubArray(nums);
        System.out.println(result);
    }

}
