public class ConsecutiveChecker {
    public boolean checkConsecutive(int a, int b, int c, int d) {
        int[] nums = {a, b, c, d};
        java.util.Arrays.sort(nums);
        return (nums[1] == nums[0] + 1) && 
               (nums[2] == nums[1] + 1) && 
               (nums[3] == nums[2] + 1);
    }
}