package mx.iteso.nlp.config;

import java.util.Properties;

import edu.stanford.nlp.pipeline.StanfordCoreNLP;

public class NLPConfig {

    private static StanfordCoreNLP pipeline;

    public static StanfordCoreNLP getPipeline() {
        if (pipeline == null) {
            Properties props = new Properties();
            props.setProperty("annotators", "tokenize,ssplit,pos,lemma,ner");
            props.setProperty("threads", "8");
            pipeline = new StanfordCoreNLP(props);
        }
        return pipeline;
    }
}