package mx.iteso.nlp.vectorization;

public class TFIDFVectorizer {

    public static double[][] computeTFIDF(double[][] bowMatrix) {

        int numDocs = bowMatrix.length;
        int vocabSize = bowMatrix[0].length;

        double[][] tfidf = new double[numDocs][vocabSize];
        double[] idf = new double[vocabSize];

        // Calcular DF (document frequency)
        for (int j = 0; j < vocabSize; j++) {
            int df = 0;
            for (int i = 0; i < numDocs; i++) {
                if (bowMatrix[i][j] > 0) {
                    df++;
                }
            }

            // Evitar división por cero
            idf[j] = Math.log((double) numDocs / (df + 1));
        }

        // Calcular TF-IDF
        for (int i = 0; i < numDocs; i++) {
            for (int j = 0; j < vocabSize; j++) {
                tfidf[i][j] = bowMatrix[i][j] * idf[j];
            }
        }

        return tfidf;
    }
}