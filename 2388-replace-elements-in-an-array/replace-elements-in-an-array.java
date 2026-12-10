import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        
        Map<Integer, Integer> indexMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            indexMap.put(nums[i], i);
        }

        // Process each operation in order
        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];

            // Find where oldVal is located and replace it
            int idx = indexMap.get(oldVal);
            nums[idx] = newVal;

            // Update the map with the new value's position
            indexMap.remove(oldVal);
            indexMap.put(newVal, idx);
        }

        return nums;
    }
}