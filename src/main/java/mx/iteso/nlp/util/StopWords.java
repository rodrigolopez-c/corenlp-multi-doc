package mx.iteso.nlp.util;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class StopWords {

    public static final Set<String> ENGLISH_STOPWORDS = new HashSet<>(Arrays.asList(
        "the","is","at","which","on","and","a","an","in","to","of","for","with","that","this","it"
    ));
}