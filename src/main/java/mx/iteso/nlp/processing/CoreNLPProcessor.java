package mx.iteso.nlp.processing;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import edu.stanford.nlp.ling.CoreLabel;
import edu.stanford.nlp.pipeline.CoreDocument;
import edu.stanford.nlp.pipeline.StanfordCoreNLP;

public class CoreNLPProcessor {

    private StanfordCoreNLP pipeline;

    public CoreNLPProcessor(StanfordCoreNLP pipeline) {
        this.pipeline = pipeline;
    }

    public DocumentStats analyze(String text) {

        CoreDocument document = new CoreDocument(text);
        pipeline.annotate(document);

        int tokenCount = 0;
        int sentenceCount = document.sentences().size();

        Map<String, Integer> posCounts = new HashMap<>();
        Map<String, Integer> nerCounts = new HashMap<>();
        List<String> lemmas = new ArrayList<>();

        for (CoreLabel token : document.tokens()) {

            tokenCount++;

            // Lemmas
            lemmas.add(token.lemma().toLowerCase());

            // POS
            String pos = token.tag();
            posCounts.merge(pos, 1, Integer::sum);

            // NER
            String ner = token.ner();
            if (!"O".equals(ner)) {
                nerCounts.merge(ner, 1, Integer::sum);
            }
        }

        return new DocumentStats(
                tokenCount,
                sentenceCount,
                posCounts,
                nerCounts,
                lemmas
        );
    }
}