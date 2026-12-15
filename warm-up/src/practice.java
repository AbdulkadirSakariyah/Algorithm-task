
import java.util.*;

public class practice {
    public void dropShort(List<String> words, String min){
        for(int index = 0; index < words.size(); index++){
            if(words.get(index).compareTo(min) < 0) {
                words.remove(words.get(index));
            }
        }
    }
//    public int countOf(List<String> words, String target){
//
//    }

    void dropShort(List<String> words, int n) {
        Iterator<String> it = words.iterator();
        while (it.hasNext()){
            if(it.next().length() < n){
                it.remove();
            }
        }
    }

    List<Integer> sorted(List<Integer> n) {
        List<Integer> copy = new ArrayList<>(n);
        Collections.sort(copy);
        return copy;
    }
}
