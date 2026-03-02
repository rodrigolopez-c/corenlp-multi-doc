package mx.iteso.nlp.processing;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CorpusStats {

    private int totalDocuments = 0;
    private int totalTokens = 0;
    private int totalSentences = 0;
    private int totalCleanTokens = 0;

    private Map<String, Integer> globalPOS = new HashMap<>();
    private Map<String, Integer> globalNER = new HashMap<>();
    private Map<String, Integer> globalTermFreq = new HashMap<>();

    public void update(DocumentStats stats, List<String> cleanTokens) {

        totalDocuments++;
        totalTokens += stats.getTokenCount();
        totalSentences += stats.getSentenceCount();
        totalCleanTokens += cleanTokens.size();

        // POS
        stats.getPosCounts().forEach((tag, count) ->
                globalPOS.merge(tag, count, Integer::sum));

        // NER
        stats.getNerCounts().forEach((ner, count) ->
                globalNER.merge(ner, count, Integer::sum));

        // Term frequencies (after cleaning)
        for (String token : cleanTokens) {
            globalTermFreq.merge(token, 1, Integer::sum);
        }
    }

    public void printGlobalReport() {

        System.out.println("\n==============================");
        System.out.println("=== CORPUS GLOBAL SUMMARY ===");
        System.out.println("==============================");

        System.out.println("Total documents: " + totalDocuments);
        System.out.println("Total tokens: " + totalTokens);
        System.out.println("Total clean tokens: " + totalCleanTokens);
        System.out.println("Total sentences: " + totalSentences);

        double avgTokens = (double) totalTokens / totalDocuments;
        System.out.println("Average tokens per document: " + avgTokens);

        double ttr = (double) globalTermFreq.size() / totalCleanTokens;
        System.out.println("Global TTR: " + ttr);

        printTopTerms(20);
        printDistribution("POS", globalPOS);
        printDistribution("NER", globalNER);
    }

    private void printTopTerms(int topN) {
        System.out.println("\n=== TOP " + topN + " TERMS ===");

        globalTermFreq.entrySet().stream()
                .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                .limit(topN)
                .forEach(entry ->
                        System.out.println(entry.getKey() + " → " + entry.getValue()));
    }

    private void printDistribution(String title, Map<String, Integer> map) {

        System.out.println("\n=== DISTRIBUTION " + title + " ===");

        int total = map.values().stream().mapToInt(Integer::intValue).sum();

        map.entrySet().stream()
                .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                .forEach(entry -> {

                    double percentage =
                            (100.0 * entry.getValue()) / total;

                    System.out.printf("%s → %.2f%%\n",
                            entry.getKey(), percentage);
                });
    }
}