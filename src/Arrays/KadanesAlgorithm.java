package Arrays;

public class KadanesAlgorithm {
public int maxSubArray(int[] nums) {
        int maxSoFar = nums[0];
        int currentSum = nums[0];

        for (int i = 1; i < nums.length; i++) {
            // Either extend the previous subarray or start new from current element
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            maxSoFar = Math.max(maxSoFar, currentSum);
        }

        return maxSoFar;
    }

    public static void main(String[] args) {
        KadanesAlgorithm ka = new KadanesAlgorithm();

        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        int result = ka.maxSubArray(nums);

        System.out.println("Maximum Subarray Sum: " + result);
    }
}
