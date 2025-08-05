import java.util.*;
class ContainsDuplicate{
    public boolean containsDuplicate(int[] nums){
        Set<Integer> visited=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            if(visited.contains(nums[i])){
                return true;
            }
            else{
                visited.add(nums[i]);
            }
        }
        return false;
    }
    public static void main(String[] args) {
        ContainsDuplicate cd=new ContainsDuplicate();
        int[] nums={1,2,2,3,4,4,5};
        boolean result=cd.containsDuplicate(nums);
        System.out.println("Contains Duplicates?"+ result);
    }
}