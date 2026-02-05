package tests;
import simon.*; // Import game classes from the simon package

public class PatternGeneratorTest {
    public static void main(String[] args) {
        System.out.println("Unit Test: PatternGenerator (AC 4.1)");
        try {
            PatternGenerator<Colour> gen = new PatternGenerator<>(Colour.values());
            gen.addStep();
            if (gen.getPattern().size() == 1) {
                System.out.println("RESULT: PASS - Generics and Collections working.");
            }
        } catch (Exception e) {
            System.out.println("RESULT: FAIL - " + e.getMessage());
        }
    }
}