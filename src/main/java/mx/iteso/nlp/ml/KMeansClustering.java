package mx.iteso.nlp.ml;

import smile.clustering.KMeans;

public class KMeansClustering {

    public static int[] cluster(double[][] data, int k) {

        KMeans kmeans = KMeans.fit(data, k);

        return kmeans.y; // etiquetas de cluster
    }
}