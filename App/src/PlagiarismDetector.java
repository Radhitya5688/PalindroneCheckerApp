import java.util.*;

class PlagiarismDetector {

    private HashMap<String, Set<String>> ngramIndex = new HashMap<>();

    public List<String> generateNgrams(String text, int n) {

        String[] words = text.split(" ");
        List<String> grams = new ArrayList<>();

        for (int i = 0; i <= words.length - n; i++) {

            StringBuilder sb = new StringBuilder();

            for (int j = 0; j < n; j++) {
                sb.append(words[i + j]).append(" ");
            }

            grams.add(sb.toString().trim());
        }

        return grams;
    }

    public void addDocument(String docId, String text) {

        List<String> grams = generateNgrams(text, 3);

        for (String gram : grams) {

            ngramIndex.putIfAbsent(gram, new HashSet<>());

            ngramIndex.get(gram).add(docId);
        }
    }

    public int checkSimilarity(String text) {

        List<String> grams = generateNgrams(text, 3);

        int matches = 0;

        for (String gram : grams) {

            if (ngramIndex.containsKey(gram))
                matches++;
        }

        return matches;
    }

    public static void main(String[] args) {

        PlagiarismDetector pd = new PlagiarismDetector();

        pd.addDocument("doc1",
                "machine learning improves computer systems");

        int similarity = pd.checkSimilarity(
                "machine learning improves performance");

        System.out.println("Matching ngrams: " + similarity);
    }
}