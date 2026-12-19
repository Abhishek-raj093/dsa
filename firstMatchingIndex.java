import java.util.ArrayList;
import java.util.*;

class Solution {
    public int firstMatchingIndex(String s) {
        int start = 0, n = s.length(), end = s.length() - 1;
        while (start <= end) {
            end = n - start - 1;
            if (s.charAt(start) == s.charAt(end))
                return start;
            start++;
        }
        return -1;
    }
}