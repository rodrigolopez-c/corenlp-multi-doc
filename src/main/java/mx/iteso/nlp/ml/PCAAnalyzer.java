package mx.iteso.nlp.ml;

import smile.feature.extraction.PCA;

public class PCAAnalyzer {

    public static double[][] reduce(double[][] tfidfMatrix, int components) {

        PCA pca = PCA.fit(tfidfMatrix);

        // Proyectar todos los componentes
        double[][] projected = pca.apply(tfidfMatrix);

        // Reducir manualmente al número deseado
        double[][] reduced = new double[projected.length][components];

        for (int i = 0; i < projected.length; i++) {
            for (int j = 0; j < components; j++) {
                reduced[i][j] = projected[i][j];
            }
        }

        return reduced;
    }
}