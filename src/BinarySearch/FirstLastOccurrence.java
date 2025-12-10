package BinarySearch;

public class FirstLastOccurrence {
public int firstOccurrence(int[] nums, int target) {
        int left = 0, right = nums.length - 1, ans = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                ans = mid;
                right = mid - 1; 
            } 
            else if (nums[mid] < target) {
                left = mid + 1;
            } 
            else {
                right = mid - 1;
            }
        }
        return ans;
    }

    // Find Last Occurrence of target
    public int lastOccurrence(int[] nums, int target) {
        int left = 0, right = nums.length - 1, ans = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                ans = mid;
                left = mid + 1; 
            } 
            else if (nums[mid] < target) {
                left = mid + 1;
            } 
            else {
                right = mid - 1;
            }
        }
        return ans;
    }

    // MAIN METHOD
    public static void main(String[] args) {
        FirstLastOccurrence obj = new FirstLastOccurrence();

        int[] nums = {2, 4, 4, 4, 7, 9};
        int target = 4;

        int first = obj.firstOccurrence(nums, target);
        int last = obj.lastOccurrence(nums, target);

        System.out.println("First Occurrence: " + first);
        System.out.println("Last Occurrence: " + last);
    }

}
