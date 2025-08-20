import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        long start = System.currentTimeMillis();
        try {
            //Using inbuilt java URL to retreive output from specified url
            URL url = new URL("https://courses.cs.washington.edu/courses/cse390c/22sp/lectures/moby.txt"); // your file URL
            BufferedReader br = new BufferedReader(new InputStreamReader(url.openStream()));

            Map<String, Integer> wordCount = new HashMap<>();

            String line;
            while ((line = br.readLine()) != null) {
                // filter out all excluded words from given input
                List<String> words = Arrays.stream(line.toLowerCase().split("[^a-zA-Z']")).filter(word -> !ExclusionsList.EXCLUSIONS.contains(word)).toList(); // split by non-words

                for (String rawWord : words) {
                    // remove leading and trailing apostrophes
                    String word = rawWord.replaceAll("^'+|'+$", "");
                    if (word.endsWith("'s") && word.length() > 2) {
                        word = word.substring(0, word.length() - 2);
                    }
                    if (word.length() > 1) {
                        wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
                    }
                }
            }
            System.out.println("Total no words in the text Ignoring contractions " + wordCount.size());

            List<Map.Entry<String, Integer>> sortedByFreq = wordCount.entrySet()
                    .stream()
                    .sorted((a, b) -> b.getValue().compareTo(a.getValue())).limit(5)
                    .toList();

            //To print top 5 highest occurrences of word
            System.out.println("Top 5 most frequently used words (excluding pronouns, prepositions, conjunctions, and articles):");
            sortedByFreq.forEach(System.out::println);

            // Unique words sorted
            List<String> uniqueWords = wordCount.keySet().stream().sorted().limit(50).toList();
            System.out.println("List all unique words in alphabetical order, excluding " +
                    "prepositions, pronouns, conjunctions, and articles.:");
            uniqueWords.forEach(System.out::println);

            long end = System.currentTimeMillis();
            long timeTakenSec = (end - start) / 1000;
            System.out.println("Total time taken in sec " + timeTakenSec);
            br.close();
        } catch (Exception e) {
            System.out.println("Error occurred " + e.getLocalizedMessage());
        }
    }
}


