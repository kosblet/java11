public class Hufflepuff extends Hogwarts {
    private int diligence;
    private int loyalty;
    private int honesty;

    public Hufflepuff(int magicPower, int transgressionDistance, int diligence, int loyalty, int honesty) {
        super(magicPower, transgressionDistance);
        this.diligence = diligence;
        this.loyalty = loyalty;
        this.honesty = honesty;
    }

    public int getDiligence() {
        return diligence;
    }

    public int getLoyalty() {
        return loyalty;
    }

    public int getHonesty() {
        return honesty;
    }

    public void setDiligence(int diligence) {
        this.diligence = diligence;
    }

    public void setLoyalty(int loyalty) {
        this.loyalty = loyalty;
    }

    public void setHonesty(int honesty) {
        this.honesty = honesty;
    }

    public int getTotalHufflepuffScore() {
        return diligence + loyalty + honesty;
    }

    @Override
    public void printDescription() {
        super.printDescription();
        System.out.println("Трудолюбие: " + diligence + ", Верность: " + loyalty + ", Честность: " + honesty);
    }

    public static void compareHufflepuffs(Hufflepuff student1, Hufflepuff student2) {
        int score1 = student1.getTotalHufflepuffScore();
        int score2 = student2.getTotalHufflepuffScore();

        if (score1 > score2) {
            System.out.println(student1.getClass().getSimpleName() + " " + student1.getDiligence() + " " +
                    student1.getLoyalty() + " " + student1.getHonesty() + " лучший Пуффендец, чем " +
                    student2.getClass().getSimpleName() + " " + student2.getDiligence() + " " +
                    student2.getLoyalty() + " " + student2.getHonesty());
        } else if (score2 > score1) {
            System.out.println(student2.getClass().getSimpleName() + " " + student2.getDiligence() + " " +
                    student2.getLoyalty() + " " + student2.getHonesty() + " лучший Пуффендец, чем " +
                    student1.getClass().getSimpleName() + " " + student1.getDiligence() + " " +
                    student1.getLoyalty() + " " + student1.getHonesty());
        } else {
            System.out.println("У " + student1.getClass().getSimpleName() + " и " + student2.getClass().getSimpleName() +
                    " одинаковые качества Пуффенда");
        }
    }
}