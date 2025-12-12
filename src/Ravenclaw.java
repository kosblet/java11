public class Ravenclaw extends Hogwarts {
    private int intelligence;
    private int wisdom;
    private int wit;
    private int creativity;

    public Ravenclaw(int magicPower, int transgressionDistance, int intelligence, int wisdom, int wit, int creativity) {
        super(magicPower, transgressionDistance);
        this.intelligence = intelligence;
        this.wisdom = wisdom;
        this.wit = wit;
        this.creativity = creativity;
    }

    public int getIntelligence() {
        return intelligence;
    }

    public int getWisdom() {
        return wisdom;
    }

    public int getWit() {
        return wit;
    }

    public int getCreativity() {
        return creativity;
    }

    public void setIntelligence(int intelligence) {
        this.intelligence = intelligence;
    }

    public void setWisdom(int wisdom) {
        this.wisdom = wisdom;
    }

    public void setWit(int wit) {
        this.wit = wit;
    }

    public void setCreativity(int creativity) {
        this.creativity = creativity;
    }

    public int getTotalRavenclawScore() {
        return intelligence + wisdom + wit + creativity;
    }

    @Override
    public void printDescription() {
        super.printDescription();
        System.out.println("Ум: " + intelligence + ", Мудрость: " + wisdom + ", Остроумие: " + wit + ", Творчество: " + creativity);
    }

    public static void compareRavenclaws(Ravenclaw student1, Ravenclaw student2) {
        int score1 = student1.getTotalRavenclawScore();
        int score2 = student2.getTotalRavenclawScore();

        if (score1 > score2) {
            System.out.println(student1.getClass().getSimpleName() + " " + student1.getIntelligence() + " " +
                    student1.getWisdom() + " " + student1.getWit() + " " + student1.getCreativity() +
                    " лучший Когтевранец, чем " + student2.getClass().getSimpleName() + " " +
                    student2.getIntelligence() + " " + student2.getWisdom() + " " + student2.getWit() +
                    " " + student2.getCreativity());
        } else if (score2 > score1) {
            System.out.println(student2.getClass().getSimpleName() + " " + student2.getIntelligence() + " " +
                    student2.getWisdom() + " " + student2.getWit() + " " + student2.getCreativity() +
                    " лучший Когтевранец, чем " + student1.getClass().getSimpleName() + " " +
                    student1.getIntelligence() + " " + student1.getWisdom() + " " + student1.getWit() +
                    " " + student1.getCreativity());
        } else {
            System.out.println("У " + student1.getClass().getSimpleName() + " и " + student2.getClass().getSimpleName() +
                    " одинаковые качества Когтевранца");
        }
    }
}