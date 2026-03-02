package mx.iteso.nlp.processing;

import java.util.ArrayList;
import java.util.List;

import mx.iteso.nlp.util.StopWords;


public class TextCleaner {

    public static List<String> clean(List<String> lemmas) {

        List<String> cleanTokens = new ArrayList<>();

        for (String lemma : lemmas) {

            if (!StopWords.ENGLISH_STOPWORDS.contains(lemma)
                && lemma.matches("[a-zA-Z]+")) {

                cleanTokens.add(lemma);
            }
        }

        return cleanTokens;
    }
}