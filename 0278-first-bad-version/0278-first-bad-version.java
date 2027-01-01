/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int left = 0, right = n, center = n / 2;

        while(left != right) {
            if(isBadVersion(center)) {
                right = center;
            }
            else {
                left = center;
            }

            if(left + 1 == right) {
                return right;
            }

            center = left + (right - left) / 2;
        }

        return center;
    }
}