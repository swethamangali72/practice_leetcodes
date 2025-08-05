public class MaxProductArray {
    public int maxProductArray(int[] nums){
        int min=nums[0];
        int max=nums[0];
        int result=max;
        for(int i=1;i<nums.length;i++){
            int cur=nums[i];
            int tempmax=Math.max(cur,Math.max(min*cur,max*cur));
            min=Math.min(cur,Math.min(min*cur,max*cur));
            max=tempmax;
            result=Math.max(max,result);
        }
        return result;
    }
    public static void main(String[] args) {
        int[] nums={5,3,1,-2,0,-5,8,-3};
        MaxProductArray mp=new MaxProductArray();
        int output=mp.maxProductArray(nums);
        System.out.println("max "+output);
    }
}
