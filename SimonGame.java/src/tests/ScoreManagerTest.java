package tests;
import simon.*;

public class ScoreManagerTest {
    public static void main(String[] args) {
        System.out.println("Unit Test: ScoreManager (AC 4.1)");
        try {
            ScoreManager sm = new ScoreManager();
            sm.addScore(100);
            System.out.println("RESULT: PASS - Score collection handled.");
        } catch (Exception e) {
            System.out.println("RESULT: FAIL - Check file permissions.");
        }
    }
}