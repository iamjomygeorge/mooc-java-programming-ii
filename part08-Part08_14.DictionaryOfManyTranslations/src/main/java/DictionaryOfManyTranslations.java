import java.util.HashMap;
import java.util.ArrayList;

public class DictionaryOfManyTranslations {

    private HashMap<String, ArrayList<String>> dictionary;

    public DictionaryOfManyTranslations() {
        dictionary = new HashMap<String, ArrayList<String>>();
    }
    
    public void add(String word, String translation) {
        dictionary.putIfAbsent(word, new ArrayList<String>());
        dictionary.get(word).add(translation);
    }

    public ArrayList<String> translate(String word) {
        if (dictionary.containsKey(word)) {
            return dictionary.get(word);
        }

        return new ArrayList<String>();
    }

    public void remove(String word) {
        if (dictionary.containsKey(word)) {
            dictionary.remove(word);
        }
    }
}
