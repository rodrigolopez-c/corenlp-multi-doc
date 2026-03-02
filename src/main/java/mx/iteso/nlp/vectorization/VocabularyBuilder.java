package mx.iteso.nlp.vectorization;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class VocabularyBuilder {

    public static Map<String, Integer> buildVocabulary(
            List<List<String>> documents,
            int maxFeatures) {

        // Contar frecuencia global
        Map<String, Integer> frequencyMap = new HashMap<>();

        for (List<String> doc : documents) {
            for (String token : doc) {
                frequencyMap.merge(token, 1, Integer::sum);
            }
        }

        // Ordenar por frecuencia descendente
        List<Map.Entry<String, Integer>> sorted =
                new ArrayList<>(frequencyMap.entrySet());

        sorted.sort((a, b) -> b.getValue().compareTo(a.getValue()));

        // Top maxFeatures
        Map<String, Integer> vocabulary = new HashMap<>();

        int index = 0;
        for (int i = 0; i < Math.min(maxFeatures, sorted.size()); i++) {
            vocabulary.put(sorted.get(i).getKey(), index++);
        }

        return vocabulary;
    }
}