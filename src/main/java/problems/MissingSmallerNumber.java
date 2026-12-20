package problems;
/**
 * Write a function:
 * class Solution { public int solution(int[] A); }
 * that, given an array A of N integers, returns the smallest positive integer (greater than 0) that does not occur in A.
 * For example, given A = [1, 3, 6, 4, 1, 2], the function should return 5.
 * Given A = [1, 2, 3], the function should return 4.
 * Given A = [−1, −3], the function should return 1.
 * Write an efficient algorithm for the following assumptions:
 * N is an integer within the range [1..100,000];
 * each element of array A is an integer within the range [−1,000,000..1,000,000].
 */

import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.stream.Collectors;

public class MissingSmallerNumber {

    public static void main(String[] args) {
        System.out.println("MissingNumber: " + getMissingSmallerNumber(new int[]{1, 3, 6, 4, 1, 2}));
        assert (getMissingSmallerNumber(new int[]{1, 3, 6, 4, 1, 2}) == 5);// : "Incorrect value";
    }

    public static int getMissingSmallerNumber(int[] numbers){
        //Arrays.sort(numbers);
        //Arrays.asList(numbers);
        Integer[] uniques = new HashSet<>(Arrays.stream(numbers).boxed().collect(Collectors.toList())).toArray(new Integer[0]);

        int missingNumber = 0;

        for (int i=0;i<uniques.length;i++) {
            if(i+1 == uniques.length) {
                missingNumber = uniques[i]+1;
                break;
            }
            if(uniques[i]+1 != uniques[i+1]){
                missingNumber = uniques[i]+1;
                break;
            }
        }

        return missingNumber;
    }
}
