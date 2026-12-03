import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class Warmup {

    public int getSecondLargest(int [] numbers){
        int largest = -1;
        int secondLargest = -1;

        for(int number : numbers){
            if(number > largest){
                secondLargest = largest;
                largest = number;
            }
            else if(number > secondLargest && number < largest) {
                secondLargest = number;
            }

        }
        return secondLargest;
    }

    public boolean isPalindrome(String word){
        int left = 0;
        int right = word.length() - 1;
        while(left < right){
            while (left < right && !Character.isLetter(word.charAt(left))){
                left++;
            }
            while (left < right && !Character.isLetter(word.charAt(right))) {
                right--;
            }
            if (Character.toLowerCase(word.charAt(left)) != Character.toLowerCase(word.charAt(right))) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }


    public boolean isAnagram(String firstWord, String secondWord) {
        int count = 0;
        for (int index = 0; index < firstWord.length(); index++) {
            for (int secondIndex = 0; secondIndex < secondWord.length(); secondIndex++) {
                if (firstWord.charAt(index) == secondWord.charAt(secondIndex)) {
                    count++;
                }
            }
        }
        return count == firstWord.length();
    }

    public int[] twoSum(int[] numbers, int target) {
        int firstIndex = -1;
        int index2 = -1;
        for (int index = 0; index < numbers.length; index++) {
            for (int secondIndex = index + 1; secondIndex < numbers.length; secondIndex++) {
                if(numbers[index] + numbers[secondIndex] == target) {
                    firstIndex = index;
                    index2 = secondIndex;
                    break;
                }
            }
        }
        return new int[]{firstIndex,index2};
    }
    // O(n) -> Linear time
    public int removeDuplicates(int[] numbers) {
        if (numbers.length == 0)return 0;
        int duplicateCount = 0;
        int length = 0;
        for (int index = 0; index < numbers.length; index++) {
            duplicateCount = 1;
            for (int secondIndex = index + 1; secondIndex < numbers.length; secondIndex++) {
                if(numbers[index] == numbers[secondIndex]){
                    duplicateCount = 2;
                    break;
                }
            }
            if(duplicateCount == 2){
                length++;
            }
        }
        return length;
    }
}
