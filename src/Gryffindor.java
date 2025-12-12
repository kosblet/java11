public class Gryffindor extends Hogwarts {
    private int nobility;
    private int honor;
    private int bravery;

    public Gryffindor(int magicPower, int transgressionDistance, int nobility, int honor, int bravery) {
        super(magicPower, transgressionDistance);
        this.nobility = nobility;
        this.honor = honor;
        this.bravery = bravery;
    }

    public int getNobility() {
        return nobility;
    }

    public int getHonor() {
        return honor;
    }

    public int getBravery() {
        return bravery;
    }

    public void setNobility(int nobility) {
        this.nobility = nobility;
    }

    public void setHonor(int honor) {
        this.honor = honor;
    }

    public void setBravery(int bravery) {
        this.bravery = bravery;
    }

    public int getTotalGryffindorScore() {
        return nobility + honor + bravery;
    }

    @Override
    public void printDescription() {
        super.printDescription();
        System.out.println("Благородство: " + nobility + ", Честь: " + honor + ", Храбрость: " + bravery);
    }

    public static void compareGryffindors(Gryffindor student1, Gryffindor student2) {
        int score1 = student1.getTotalGryffindorScore();
        int score2 = student2.getTotalGryffindorScore();

        if (score1 > score2) {
            System.out.println(student1.getClass().getSimpleName() + " " + student1.getNobility() + " " +
                    student1.getHonor() + " " + student1.getBravery() + " лучший Гриффиндорец, чем " +
                    student2.getClass().getSimpleName() + " " + student2.getNobility() + " " +
                    student2.getHonor() + " " + student2.getBravery());
        } else if (score2 > score1) {
            System.out.println(student2.getClass().getSimpleName() + " " + student2.getNobility() + " " +
                    student2.getHonor() + " " + student2.getBravery() + " лучший Гриффиндорец, чем " +
                    student1.getClass().getSimpleName() + " " + student1.getNobility() + " " +
                    student1.getHonor() + " " + student1.getBravery());
        } else {
            System.out.println("У " + student1.getClass().getSimpleName() + " и " + student2.getClass().getSimpleName() +
                    " одинаковые качества Гриффиндорца");
        }
    }
}