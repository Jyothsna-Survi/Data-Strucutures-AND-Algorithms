package BinarySearch;

public class SearchInRotatedSortedArray {
public int search(int[] nums, int target) {
        int left = 0, right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) return mid;

            // Left side sorted
            if (nums[left] <= nums[mid]) {
                if (nums[left] <= target && target < nums[mid]) {
                    right = mid - 1;  // search left
                } else {
                    left = mid + 1;   // search right
                }
            } 
            // Right side sorted
            else {
                if (nums[mid] < target && target <= nums[right]) {
                    left = mid + 1;  // search right
                } else {
                    right = mid - 1; // search left
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        SearchInRotatedSortedArray sra = new SearchInRotatedSortedArray();
        int[] nums = {4,5,6,7,0,1,2};
        int target = 0;

        System.out.println("Index: " + sra.search(nums, target));
    }
}
