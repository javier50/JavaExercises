package problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class BinaryGap {

    /**
     * A binary gap within a positive integer N is any maximal sequence of consecutive zeros that is surrounded by ones at both ends in the binary representation of N.
     * For example, number 9 has binary representation 1001 and contains a binary gap of length 2.
     * The number 529 has binary representation 1000010001 and contains two binary gaps: one of length 4 and one of length 3.
     * The number 20 has binary representation 10100 and contains one binary gap of length 1.
     * The number 15 has binary representation 1111 and has no binary gaps.
     * The number 32 has binary representation 100000 and has no binary gaps.
     * Write a function:
     * class Solution { public int solution(int N); }
     * that, given a positive integer N, returns the length of its longest binary gap. The function should return 0 if N doesn't contain a binary gap.
     * For example,
     * given N = 1041 the function should return 5, because N has binary representation 10000010001 and so its longest binary gap is of length 5.
     * Given N = 32 the function should return 0, because N has binary representation '100000' and thus no binary gaps.
     * Write an efficient algorithm for the following assumptions:
     * N is an integer within the range [1..2,147,483,647].
     * */
    public static void main(String[] args){
        List<Integer> arr = new ArrayList<>(Arrays.asList(9, 529,20, 15, 32, 1041, 1605));
        long start = System.currentTimeMillis(); // Start time
        arr.forEach(i -> {
            System.out.printf("maximal sequence of consecutive zeros: %d\n\n", getBinaryGap(i));
        });
        long end = System.currentTimeMillis();   // End time
        long executionTime = end - start;
    }

    public static int getBinaryGap(int number){
        String binaryS = Integer.toBinaryString(number);
        System.out.printf("Number %d; Binary: %s \n", number, binaryS);
        //System.out.printf("last index: %d, length: %d\n", binaryS.lastIndexOf("1"), binaryS.length());
        if(binaryS.lastIndexOf("1")+1 != binaryS.length()){
            binaryS = binaryS.substring(0, binaryS.lastIndexOf("1"));
        } else if(binaryS.lastIndexOf("1") == 0) {
            return 0;
        }
        String[] gaps = Arrays.stream(binaryS.split("1")).filter(s -> s.length() > 0).toArray(String[]::new);

        if(gaps.length==0){
            return 0;
        }

        //Arrays.stream(gaps).sorted(Comparator.reverseOrder()).forEach(System.out::println);
        String gapS = Arrays.stream(gaps).sorted(Comparator.reverseOrder()).findFirst().get();

        return gapS.length();
    }

}
