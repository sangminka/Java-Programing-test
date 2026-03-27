public class Student {
    private String name;
    private int[] scores;

    public void setName(String name) {
        this.name = name;
    }

    public void setScores(int[] scores) {
        this.scores = scores;
    }

    public String getName() {
        return name;
    }

    public int[] getScores() {
        return scores;
    }

    public double getAverage() {
        int sum = 0;
        for (int i = 0; i < this.scores.length; i++) {
            sum += this.scores[i];
        }

        double avg = (double) sum / this.scores.length;

        return Math.round(avg * 10) / 10.0;
    }

    public String getGrade() {
        if (getAverage() >= 90) {
            return "A";
        } else if (getAverage() >= 80) {
            return "B";
        } else if (getAverage() >= 70) {
            return "C";
        } else if (getAverage() >= 60) {
            return "D";
        } else {
            return "F";
        }
    }
}
