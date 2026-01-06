import java.util.HashMap;
import java.util.Map;

public class TwoSun {

    public int[] twoSum(int[]nums, int target){
      Map<Integer, Integer> check = new HashMap<>();
      int n = nums.length;

      for(int i=0; i < n; i++){
      
        int complement = target-nums[i];
      
        if (check.containsKey(complement)) {
          return new int[]{check.get(complement), i};
        }
        check.put(nums[i], i);
      }
      return null;
    }

    public static void main(String[] args) {
      TwoSun ts = new TwoSun();
      int[] nums = {2, 7, 11, 15};
      int target = 13;
      int[] result = ts.twoSum(nums, target);
      if(result != null){
        System.out.println("Resultdo: " + result[0] + ", " + result[1]);
      } else {
        System.out.println("No two sum results");
      }
    }
}
