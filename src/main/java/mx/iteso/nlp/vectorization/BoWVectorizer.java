package mx.iteso.nlp.vectorization;

import java.util.List;
import java.util.Map;

public class BoWVectorizer {

    public static double[][] vectorize(
            List<List<String>> documents,
            Map<String, Integer> vocabulary) {

        int numDocs = documents.size();
        int vocabSize = vocabulary.size();

        double[][] matrix = new double[numDocs][vocabSize];

        for (int i = 0; i < numDocs; i++) {

            for (String word : documents.get(i)) {

                Integer index = vocabulary.get(word);
                if (index != null) {
                    matrix[i][index] += 1.0;
                }
            }
        }

        return matrix;
    }
}