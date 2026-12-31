public class InterpolationSearch {

    public static class SearchResult {
        public final int index;
        public final long comparisons;
        public final long executionTimeNs;

        public SearchResult(int index, long comparisons, long executionTimeNs) {
            this.index = index;
            this.comparisons = comparisons;
            this.executionTimeNs = executionTimeNs;
        }
    }

    /**
     * Melakukan Interpolation Search pada array terurut (ascending).
     * Mengembalikan index (int, -1 jika tidak ditemukan), comparisons (long),
     * dan executionTimeNs (long).
     */
    public static SearchResult search(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        long comparisons = 0;

        long startTime = System.nanoTime();

        while (low <= high && target >= arr[low] && target <= arr[high]) {
            if (arr[high] == arr[low]) {
                comparisons++;
                if (arr[low] == target) {
                    long endTime = System.nanoTime();
                    return new SearchResult(low, comparisons, endTime - startTime);
                } else {
                    break;
                }
            }

            int pos = low + (int) (((double) (high - low) / (arr[high] - arr[low])) * (target - arr[low]));

            comparisons++;
            if (arr[pos] == target) {
                long endTime = System.nanoTime();
                return new SearchResult(pos, comparisons, endTime - startTime);
            }

            comparisons++;
            if (arr[pos] < target) {
                low = pos + 1;
            } else {
                high = pos - 1;
            }
        }

        long endTime = System.nanoTime();
        return new SearchResult(-1, comparisons, endTime - startTime);
    }
}