import java.util.List;

public final class TestCaseGenerator {
    private TestCaseGenerator() {}

    // Deterministic prototype; no external AI service is invoked.
    public static List<String> generate(String story) {
        if (story == null || story.isBlank()) {
            throw new IllegalArgumentException("User story is required");
        }
        return List.of("Positive: " + story.strip(),
                       "Negative: invalid input for " + story.strip(),
                       "Boundary: minimum and maximum input for " + story.strip());
    }
}
