# CoreNLP Multi-Document Analyzer

## Overview

This project implements a complete Natural Language Processing (NLP) pipeline in Java using Stanford CoreNLP to analyze multiple `.txt` documents.

The system performs:

- Tokenization and sentence segmentation
- Part-of-Speech (POS) tagging (Penn Treebank Tagset)
- Lemmatization
- Named Entity Recognition (NER)
- Text cleaning (normalization and stopword removal)
- Bag of Words construction
- TF-IDF vectorization
- Dimensionality reduction using PCA
- Unsupervised clustering with K-Means
- Global corpus statistics (TTR, POS distribution, NER distribution, etc.)

The objective is to structurally and thematically analyze an unlabeled corpus of text documents.

---

## NLP Pipeline

The Stanford CoreNLP pipeline used in this project includes the following annotators:
- tokenize, ssplit, pos, lemma, ner

Processing flow:

Text  
→ Tokenization  
→ Sentence segmentation  
→ POS tagging  
→ Lemmatization  
→ Named Entity Recognition  
→ Text cleaning  
→ Vectorization (BoW + TF-IDF)  
→ PCA  
→ Clustering  

---

## Dependencies

This project uses:

- Java 23
- Maven
- Stanford CoreNLP
- Smile (for PCA and K-Means)

Main dependencies (defined in `pom.xml`):

- `edu.stanford.nlp:stanford-corenlp`
- `com.github.haifengl:smile-core`

---

## Requirements

- JDK 23 installed
- Maven 3.8+
- At least 4–6 GB of RAM recommended (due to PCA and NER memory usage)

---

## Project Structure

src/
└── main/
├── java/
│ └── mx/iteso/nlp/
│ ├── config/
│ ├── io/
│ ├── processing/
│ ├── util/
│ ├── vectorization/
│ ├── ml/
│ └── App.java
└── resources/
  └── documents/


All `.txt` files must be placed in:


---

## Build

From the root directory:

```bash
mvn clean install
```

## Run

Execute with sufficient memory allocation:

```bash
mvn exec:java '-Dexec.mainClass=mx.iteso.nlp.App' '-Dexec.jvmArgs="-Xms2g -Xmx6g"'
```

---

## Technical Considerations

- The vocabulary is limited to the 5000 most frequent terms to prevent quadratic memory explosion during PCA computation.
- The analysis is fully unsupervised (no ground-truth labels).
- Stanford CoreNLP provides high linguistic accuracy but has significant computational cost.

## Limitations

- Classical PCA scales quadratically with the number of features.
- Processing time increases significantly with corpus size.
- Clustering results are exploratory and not externally validated.

---

Academic project focused on experimental NLP analysis using Stanford CoreNLP.