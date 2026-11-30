package example;

public class PassingScores {
    public int countPassingScores(int firstScore, int secondScore) {
        int passingCount = 0;
        for (int score : new int[] {firstScore, secondScore}) {
            if (score >= 50) {
                passingCount++;
            }
        }
        return passingCount;
    }

    public static void main(String[] args) {
        System.out.println(new PassingScores().countPassingScores(50, 75));
    }
}
