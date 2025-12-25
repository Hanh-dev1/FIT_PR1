package Tutorial_08;

import java.util.*;

public class BuildVocabulary {
    public static void main (String[] args) {
        String text = "Video provides a powerful way to help you prove your point. When you click Online Video, " +
                "you can paste in the embed code for the video you want to add.";
        text = text.toLowerCase();
        String[] word = text.split("\\W+"); //bo het dau cham phay
        Set<String> vocab = new TreeSet<>();
        for(String w: word) {
            vocab.add(w);
        }
        System.out.println(vocab);
    }
}
