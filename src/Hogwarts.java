public class Hogwarts {
    private int magicPower;
    private int transgressionDistance;

    public Hogwarts(int magicPower, int transgressionDistance) {
        this.magicPower = magicPower;
        this.transgressionDistance = transgressionDistance;
    }

    public int getMagicPower() {
        return magicPower;
    }

    public int getTransgressionDistance() {
        return transgressionDistance;
    }

    public void setMagicPower(int magicPower) {
        this.magicPower = magicPower;
    }

    public void setTransgressionDistance(int transgressionDistance) {
        this.transgressionDistance = transgressionDistance;
    }

    public int getTotalHogwartsScore() {
        return magicPower + transgressionDistance;
    }

    public void printDescription() {
        System.out.println("Магическая сила: " + magicPower + ", Расстояние трансгрессии: " + transgressionDistance);
    }

    public static void compareStudents(Hogwarts student1, Hogwarts student2) {
        int score1 = student1.getTotalHogwartsScore();
        int score2 = student2.getTotalHogwartsScore();

        if (score1 > score2) {
            System.out.println(student1.getClass().getSimpleName() + " обладает большей мощностью магии, чем " + student2.getClass().getSimpleName());
        } else if (score2 > score1) {
            System.out.println(student2.getClass().getSimpleName() + " обладает большей мощностью магии, чем " + student1.getClass().getSimpleName());
        } else {
            System.out.println("У " + student1.getClass().getSimpleName() + " и " + student2.getClass().getSimpleName() + " одинаковая мощность магии");
        }
    }
}