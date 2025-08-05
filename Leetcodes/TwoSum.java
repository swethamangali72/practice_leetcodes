import java.util.HashMap;
import java.util.Map;
class TwoSum{
    public int[] twosum(int[] nums,int target){
        Map<Integer,Integer> map=new HashMap<>();
        for (int i=0;i<nums.length;i++){
            int diff = target - nums[i];
            if(map.containsKey(diff)){
                return new int[]{map.get(diff),i};
            }
            map.put(nums[i],i);
        } 
        return null;    
    } 
    public static void main(String[] args){
        TwoSum obj=new TwoSum();
        int[] nums={2,7,11,15};
        int target=13;
        int[] result=obj.twosum(nums,target);
        if(result!=null){
            System.out.println("Indices:" +result[0] + "," +result[1]);
        }
        else{
            System.out.println("no two sum solution sound");
        }
    }   
}

