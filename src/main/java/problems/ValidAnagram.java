package problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ValidAnagram {
    /**
     * Two words are anagrams if they contain the same letters but in a different order.
     * Here are a few examples of anagram pairs:
     * “Listen” and “Silent”“Binary” and “Brainy”“Paris” and “pairs”
     * We want to create a method that :
     * For a given input of two strings, return a boolean TRUE if the two strings are anagrams,
     * false otherwise.
     *
     * # All of these return True
     * "William Shakespeare" = "I am a weakish speller"
     * "Madam Curie" = "Radium came"
     * "Ronald Wilson Reagan" = "Insane anglo warlord"
     * "George Bush" = "He bugs Gore"
     * "Tom Marvolo Riddle" = "I am Lord Voldemort"
     *
     * # All of these return False
     * 'Florida', 'i oil sauna' # Try Louisiana
     * 'New York', 'on my wig' # Try Wyoming
     * 'Georgia', 'navy sin panel' # Try Pennsylvania
     * @param args
     */
    public static void main(String[] args) {
        ValidAnagram main = new ValidAnagram();
        System.out.println(main.isAnagram("anagram", "nagaram"));
        System.out.println(main.isAnagram("rat", "car"));
        System.out.println(main.isAnagram("Madam Curie", "Radium came"));
        System.out.println(main.isAnagram2("Madam Curie", "Radium came"));
        System.out.println(main.isAnagram("Tom Marvolo Riddle", "I am Lord Voldemort"));
        System.out.println(main.isAnagram2("Tom Marvolo Riddle", "I am Lord Voldemort"));
    }

    public boolean isAnagram(String word1, String word2) {
        char[] word1A = word1.toLowerCase().replaceAll(" ", "").toCharArray();
        char[] word2A = word2.toLowerCase().replaceAll(" ", "").toCharArray();

        if (word1A.length != word2A.length) {
            return false;
        }

        Arrays.sort(word1A);
        Arrays.sort(word2A);

        return Arrays.equals(word1A,word2A);
    }

    public boolean isAnagram2(String str1, String str2) {
        List<String> s1L = new ArrayList<>(Arrays.asList(str1.toLowerCase().replaceAll(" ", "").split("")));
        List<String> s2L = new ArrayList<>(Arrays.asList(str2.toLowerCase().replaceAll(" ", "").split("")));

        if (s2L.size() != s2L.size()) {
            return false;
        }

        for(String c : s1L){
            if(s2L.contains(c)){
                s2L.remove(s2L.indexOf(c));
            }
        }

        return (s2L.size() == 0);
    }
}
