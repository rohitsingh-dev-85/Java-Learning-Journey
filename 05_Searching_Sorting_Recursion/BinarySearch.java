public class BinarySearch {
    public static int searchIterative(int[] nums, int target) {
        int low = 0, high = nums.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] == target) return mid;
            if (nums[mid] < target) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] sorted = {3, 8, 14, 21, 35, 42, 56};
        System.out.println("Index of 35: " + searchIterative(sorted, 35));
    }
}
