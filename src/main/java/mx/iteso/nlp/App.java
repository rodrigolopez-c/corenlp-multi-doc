package mx.iteso.nlp;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import edu.stanford.nlp.pipeline.StanfordCoreNLP;
import mx.iteso.nlp.config.NLPConfig;
import mx.iteso.nlp.io.DocumentLoader;
import mx.iteso.nlp.ml.KMeansClustering;
import mx.iteso.nlp.ml.PCAAnalyzer;
import mx.iteso.nlp.processing.CoreNLPProcessor;
import mx.iteso.nlp.processing.CorpusStats;
import mx.iteso.nlp.processing.DocumentStats;
import mx.iteso.nlp.processing.TextCleaner;
import mx.iteso.nlp.vectorization.BoWVectorizer;
import mx.iteso.nlp.vectorization.TFIDFVectorizer;
import mx.iteso.nlp.vectorization.VocabularyBuilder;

public class App {

    public static void main(String[] args) throws Exception {

        long globalStart = System.currentTimeMillis();

        String folderPath = "src/main/resources/documents";

        // Cargar documentos
        List<String> documents = DocumentLoader.loadDocuments(folderPath);
        System.out.println("Total documents loaded: " + documents.size());

        // Inicializar pipeline
        StanfordCoreNLP pipeline = NLPConfig.getPipeline();
        CoreNLPProcessor processor = new CoreNLPProcessor(pipeline);

        // Estructuras globales
        List<List<String>> cleanedDocuments = new ArrayList<>();
        CorpusStats corpusStats = new CorpusStats();

        System.out.println("\nProcessing entire corpus...\n");

        // Procesamiento global
        for (String text : documents) {

            DocumentStats stats = processor.analyze(text);

            List<String> cleanTokens =
                    TextCleaner.clean(stats.getLemmas());

            cleanedDocuments.add(cleanTokens);

            // Actualizar estadísticas globales
            corpusStats.update(stats, cleanTokens);
        }

        System.out.println("NLP processing completed.\n");

        // Construir vocabulario
        Map<String, Integer> vocabulary =
        VocabularyBuilder.buildVocabulary(cleanedDocuments, 5000);

        System.out.println("Vocabulary size: "
                + vocabulary.size());

        // Bag of Words
        double[][] bowMatrix =
                BoWVectorizer.vectorize(cleanedDocuments, vocabulary);

        // TF-IDF
        double[][] tfidfMatrix =
                TFIDFVectorizer.computeTFIDF(bowMatrix);

        System.out.println("TF-IDF matrix generated: "
                + tfidfMatrix.length + " x "
                + tfidfMatrix[0].length);

        // PCA (reducción a 2 dimensiones)
        double[][] reduced =
                PCAAnalyzer.reduce(tfidfMatrix, 2);

        System.out.println("PCA reduction completed.");

        // Clustering
        int k = 3;
        int[] clusters =
                KMeansClustering.cluster(tfidfMatrix, k);

        // Mostrar tamaño de cada cluster
        int[] clusterCounts = new int[k];
        for (int c : clusters) {
            clusterCounts[c]++;
        }

        // Reporte global final
        corpusStats.printGlobalReport();

        long globalEnd = System.currentTimeMillis();
        System.out.println("\nTotal execution time: "
                + (globalEnd - globalStart) + " ms");
    }
}