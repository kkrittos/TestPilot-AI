public class TestCaseGeneratorTest {
    public static void main(String[] args) {
        var cases = TestCaseGenerator.generate("Login");
        if (cases.size() != 3 || !cases.get(0).equals("Positive: Login")
                || !cases.get(1).startsWith("Negative:")
                || !cases.get(2).startsWith("Boundary:")) {
            throw new AssertionError("Unexpected generated cases");
        }
        for (String invalid : new String[]{null, "", "  "}) {
            try {
                TestCaseGenerator.generate(invalid);
                throw new AssertionError("Blank input accepted");
            } catch (IllegalArgumentException expected) {
                // Expected validation behavior.
            }
        }
        System.out.println("All prototype checks passed");
    }
}
