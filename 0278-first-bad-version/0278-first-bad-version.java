public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int left = 1, right = n;

        while (left < right) {
            int mid = left + (right - left) / 2;  // avoids overflow

            if (isBadVersion(mid)) {
                right = mid;       // mid could be the first bad one
            } else {
                left = mid + 1;    // mid is good, so skip it
            }
        }
        return left;
    }
}