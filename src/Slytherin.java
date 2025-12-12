public class Slytherin extends Hogwarts {
    private int cunning;
    private int decisiveness;
    private int ambition;
    private int resourcefulness;
    private int desireForPower;

    public Slytherin(int magicPower, int transgressionDistance, int cunning, int decisiveness, int ambition, int resourcefulness, int desireForPower) {
        super(magicPower, transgressionDistance);
        this.cunning = cunning;
        this.decisiveness = decisiveness;
        this.ambition = ambition;
        this.resourcefulness = resourcefulness;
        this.desireForPower = desireForPower;
    }

    public int getCunning() {
        return cunning;
    }

    public int getDecisiveness() {
        return decisiveness;
    }

    public int getAmbition() {
        return ambition;
    }

    public int getResourcefulness() {
        return resourcefulness;
    }

    public int getDesireForPower() {
        return desireForPower;
    }

    public void setCunning(int cunning) {
        this.cunning = cunning;
    }

    public void setDecisiveness(int decisiveness) {
        this.decisiveness = decisiveness;
    }

    public void setAmbition(int ambition) {
        this.ambition = ambition;
    }

    public void setResourcefulness(int resourcefulness) {
        this.resourcefulness = resourcefulness;
    }

    public void setDesireForPower(int desireForPower) {
        this.desireForPower = desireForPower;
    }

    public int getTotalSlytherinScore() {
        return cunning + decisiveness + ambition + resourcefulness + desireForPower;
    }

    @Override
    public void printDescription() {
        super.printDescription();
        System.out.println("Хитрость: " + cunning + ", Решительность: " + decisiveness + ", Амбициозность: " + ambition +
                ", Находчивость: " + resourcefulness + ", Жажда власти: " + desireForPower);
    }

    public static void compareSlytherins(Slytherin student1, Slytherin student2) {
        int score1 = student1.getTotalSlytherinScore();
        int score2 = student2.getTotalSlytherinScore();

        if (score1 > score2) {
            System.out.println(student1.getClass().getSimpleName() + " " + student1.getCunning() + " " +
                    student1.getDecisiveness() + " " + student1.getAmbition() + " " +
                    student1.getResourcefulness() + " " + student1.getDesireForPower() +
                    " лучший Слизеринец, чем " + student2.getClass().getSimpleName() + " " +
                    student2.getCunning() + " " + student2.getDecisiveness() + " " +
                    student2.getAmbition() + " " + student2.getResourcefulness() + " " +
                    student2.getDesireForPower());
        } else if (score2 > score1) {
            System.out.println(student2.getClass().getSimpleName() + " " + student2.getCunning() + " " +
                    student2.getDecisiveness() + " " + student2.getAmbition() + " " +
                    student2.getResourcefulness() + " " + student2.getDesireForPower() +
                    " лучший Слизеринец, чем " + student1.getClass().getSimpleName() + " " +
                    student1.getCunning() + " " + student1.getDecisiveness() + " " +
                    student1.getAmbition() + " " + student1.getResourcefulness() + " " +
                    student1.getDesireForPower());
        } else {
            System.out.println("У " + student1.getClass().getSimpleName() + " и " + student2.getClass().getSimpleName() +
                    " одинаковые качества Слизерина");
        }
    }
}