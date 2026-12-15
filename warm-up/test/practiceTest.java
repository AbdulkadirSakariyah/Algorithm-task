import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class practiceTest {
    private practice practice;
    private List<String> words;

    @BeforeEach
    public void setUp(){
        practice = new practice();
        List<String> words = new ArrayList<>();
        words.add("Adekunle");
        words.add("Bola");
        words.add("zin");
    }
    @Test
    public void removeEveryWordShorterThanTheMinimum(){
        practice.dropShort(words, 4);
        assertEquals(words.size(), 2);
    }
    @Test
    public void countTheNumberOfTimeACharacterAppears(){

    }
}