public class Student {
    private String name;
    private int[] score;

    public void setName(String name) {
        this.name = name;
    }

    public void setScore(int[] score) {
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public int[] getScore() {
        return score;
    }

    public double getAverage() {
        int sum = 0;
        for (int i = 0; i < this.score.length; i++) {
            sum += this.score[i];
        }

        double avg = (double) sum / this.score.length;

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
