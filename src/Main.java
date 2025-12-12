public class Main {
    public static void main(String[] args) {
        // Создаем студентов
        Gryffindor harry = new Gryffindor(90, 80, 85, 90, 88);
        Gryffindor hermione = new Gryffindor(95, 85, 95, 98, 92);
        Gryffindor ron = new Gryffindor(80, 75, 70, 80, 75);

        Slytherin draco = new Slytherin(85, 75, 80, 85, 90, 82, 88);
        Slytherin graham = new Slytherin(75, 70, 70, 75, 80, 72, 78);
        Slytherin gregory = new Slytherin(70, 65, 65, 70, 75, 68, 72);

        Hufflepuff zacharias = new Hufflepuff(70, 65, 60, 75, 70);
        Hufflepuff cedric = new Hufflepuff(85, 80, 85, 90, 88);
        Hufflepuff justin = new Hufflepuff(75, 70, 75, 80, 75);

        Ravenclaw cho = new Ravenclaw(80, 75, 85, 80, 75, 82);
        Ravenclaw padma = new Ravenclaw(85, 80, 88, 85, 80, 85);
        Ravenclaw marcus = new Ravenclaw(75, 70, 80, 75, 70, 78);

        // Примеры описания студентов
        System.out.println("Описание Гарри:");
        harry.printDescription();
        System.out.println();

        System.out.println("Описание Драко:");
        draco.printDescription();
        System.out.println();

        // Сравнение студентов одного факультета
        System.out.println("Сравнение Гриффиндорцев:");
        Gryffindor.compareGryffindors(hermione, ron);
        System.out.println();

        System.out.println("Сравнение Пуффендец:");
        Hufflepuff.compareHufflepuffs(cedric, zacharias);
        System.out.println();

        System.out.println("Сравнение Когтевранцев:");
        Ravenclaw.compareRavenclaws(padma, cho);
        System.out.println();

        System.out.println("Сравнение Слизеринцев:");
        Slytherin.compareSlytherins(draco, graham);
        System.out.println();

        // Сравнение студентов разных факультетов
        System.out.println("Сравнение студентов разных факультетов:");
        Hogwarts.compareStudents(draco, zacharias);
        System.out.println();

        // Еще примеры
        System.out.println("Сравнение Гарри и Драко:");
        Hogwarts.compareStudents(harry, draco);
    }
}