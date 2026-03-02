package mx.iteso.nlp.processing;

import java.util.List;
import java.util.Map;

public class DocumentStats {

    private int tokenCount;
    private int sentenceCount;
    private Map<String, Integer> posCounts;
    private Map<String, Integer> nerCounts;
    private List<String> lemmas;

    public DocumentStats(int tokenCount,
                         int sentenceCount,
                         Map<String, Integer> posCounts,
                         Map<String, Integer> nerCounts,
                         List<String> lemmas) {

        this.tokenCount = tokenCount;
        this.sentenceCount = sentenceCount;
        this.posCounts = posCounts;
        this.nerCounts = nerCounts;
        this.lemmas = lemmas;
    }

    public int getTokenCount() {
        return tokenCount;
    }

    public int getSentenceCount() {
        return sentenceCount;
    }

    public Map<String, Integer> getPosCounts() {
        return posCounts;
    }

    public Map<String, Integer> getNerCounts() {
        return nerCounts;
    }

    public List<String> getLemmas() {
        return lemmas;
    }
}