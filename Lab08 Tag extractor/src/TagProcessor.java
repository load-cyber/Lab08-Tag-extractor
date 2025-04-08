import java.util.*;
import java.util.regex.*;

public class TagProcessor {

    public static Map<String, Integer> extractTags(String content, Set<String> stopWords) {
        Map<String, Integer> wordFreq = new TreeMap<>();

        Pattern pattern = Pattern.compile("[a-zA-Z]+");
        Matcher matcher = pattern.matcher(content.toLowerCase());

        while (matcher.find()) {
            String word = matcher.group();
            if (!stopWords.contains(word)) {
                wordFreq.put(word, wordFreq.getOrDefault(word, 0) + 1);
            }
        }

        return wordFreq;
    }

    public static String formatMap(Map<String, Integer> map) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            sb.append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
        }
        return sb.toString();
    }
}
