package HelloWorld;


import java.util.Arrays;

public class array {
    public static void main(String[] args){
        int[] numbers = new int[5];
        numbers[0] = 1;
        numbers[1] = 2;

        int[] nums = {10,6,1,9,2};
        Arrays.sort(nums);
        int[][] multiDimArray= new int[2][3];
        multiDimArray[0][0] = 1;

        int[][] multiDimArray1= {{1,2,3},{4,5,6}};

        System.out.println(numbers);
        System.out.println(Arrays.toString(numbers));
        System.out.println(Arrays.toString(nums));
        System.out.println(nums.length);
        System.out.println(Arrays.deepToString(multiDimArray));
        System.out.println(Arrays.deepToString(multiDimArray1));


    }
}
