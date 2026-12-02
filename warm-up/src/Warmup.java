import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class Warmup {

    public int getSecondLargest(int [] numbers){
        int largest = 0;
        int secondLargest = 0;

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

//    public boolean isPalindrome(String word){
//        word.equalsIgnoreCase()
//    }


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
}
