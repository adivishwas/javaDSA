import java.util.*;
class  leetcode167twoSum{
    public static int[] twoSum(int[] numbers, int target) {

        int left = 0;
        int right = numbers.length - 1;

        while(left<right){
            if(numbers[left] + numbers[right] < target){
                left++;
            }
            else if(numbers[left] + numbers[right] > target){
                right--;
            }
            else
            {
                return new int[]{left+1, right+1};
            }
        }

        return null;
        
    }

    public static void main(String args[]){
        int numbers0[]={2,7,11,15};
        int numbers1[]={2,3,4,5,6,7,11,15};
        int target = 9;

        int arr[]= twoSum(numbers0, target);
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(twoSum(numbers0, target)));

        int arr1[]= twoSum(numbers1, target);
        System.out.println(arr1[0] +" "+ arr1[1]);
    }
}