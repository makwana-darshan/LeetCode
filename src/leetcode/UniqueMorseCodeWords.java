package leetcode;

import java.util.HashSet;
import java.util.Set;

public class UniqueMorseCodeWords {
    private static final String[] MORSE = {
            ".-", "-...", "-.-.", "-..", ".", "..-.", "--.", "....", "..",
            ".---", "-.-", ".-..", "--", "-.", "---", ".--.", "--.-", ".-.",
            "...", "-", "..-", "...-", ".--", "-..-", "-.--", "--.."
    };
    public int uniqueMorseRepresentations(String[] words) {
        Set<String> seen = new HashSet<>();
        StringBuilder sb = new StringBuilder(48);
        for (String word : words) {
            sb.setLength(0);
            for (int j = 0; j < word.length(); j++) {
                sb.append(MORSE[word.charAt(j) - 'a']);
            }
            seen.add(sb.toString());
        }
        return seen.size();
    }
}
