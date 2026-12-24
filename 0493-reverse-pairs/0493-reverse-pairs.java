
class Solution {

    int count = 0;

    // Count Reverse Pairs
    private void countPairs(int[] nums, int left, int mid, int high) {

        

        for (int i = left; i <= mid; i++) {

            int right = mid + 1;

            while (right <= high && (long) nums[i] > 2L * nums[right]) {

                
                right++;
            }

            count += right - ( mid + 1 ) ;
        }
    }

    // Merge Two Sorted Arrays
    public void merge(int[] nums, int low, int mid, int high) {

        int[] temp = new int[high - low + 1];

        int left = low;
        int right = mid + 1;
        int k = 0;

        while (left <= mid && right <= high) {

            if (nums[left] <= nums[right]) {
                temp[k++] = nums[left++];
            } else {
                temp[k++] = nums[right++];
            }
        }

        while (left <= mid) {
            temp[k++] = nums[left++];
        }

        while (right <= high) {
            temp[k++] = nums[right++];
        }

        for (int i = 0; i < temp.length; i++) {
            nums[low + i] = temp[i];
        }
    }

    // Merge Sort
    private void mergeSort(int[] nums, int low, int high) {

        if (low >= high) {
            return;
        }

        int mid = low + (high - low) / 2;

        mergeSort(nums, low, mid);

        mergeSort(nums, mid + 1, high);

        // First count reverse pairs
        countPairs(nums, low, mid, high);

        // Then merge
        merge(nums, low, mid, high);
    }

    public int reversePairs(int[] nums) {

        count = 0;

        mergeSort(nums, 0, nums.length - 1);

        return count;
    }
}
