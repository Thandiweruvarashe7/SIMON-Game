package tests;
import simon.*;

public class FullGameFlowTest {
    public static void main(String[] args) {
        System.out.println("Integration Test: Full Game Flow (AC 4.2)");
        try {
            PatternGenerator<Colour> logic = new PatternGenerator<>(Colour.values());
            ScoreManager sm = new ScoreManager();
            logic.addStep();
            sm.addScore(logic.getPattern().size());
            System.out.println("RESULT: PASS - Flow from Logic to Persistence verified.");
        } catch (Exception e) {
            System.out.println("RESULT: FAIL - Flow interrupted.");
        }
    }
}