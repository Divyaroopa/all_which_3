import java.util.Set;
import java.util.HashSet;

public class ExclusionsList {
    public static final Set<String> EXCLUSIONS = new HashSet<>(Set.of(
            // Articles
            "a", "an", "the",

            // Pronouns
            "i", "me", "my", "mine", "we", "us", "our", "ours",
            "you", "your", "yours",
            "he", "him", "his", "she", "her", "hers", "it", "its",
            "they", "them", "their", "theirs", "this", "that",

            // Prepositions
            "in", "on", "at", "by", "for", "from", "of", "to", "with",
            "about", "against", "between", "into", "through", "during",
            "before", "after", "above", "below", "over", "under",

            // Conjunctions
            "and", "or", "but", "if", "while", "although", "because",
            "as", "so", "than", "though", "unless", "until",

            // Modal / auxiliary verbs
            "is", "am", "are", "was", "were", "be", "been", "being",
            "do", "does", "did",
            "have", "has", "had",
            "shall", "should", "will", "would", "can", "could", "may", "might", "must",

            // Common stopwords (negations, adverbs, fillers)
            "not", "no", "nor", "now", "then", "once", "there", "here", "very"
    ));
}
