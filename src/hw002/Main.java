package hw002;

public class Main {
    public static void main(String[] args) {
        // Задача 1
        var dog = 8.0;
        var cat = 3.6;
        var paper = 763789;

        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);

        // Задача 2

        dog += 4;
        cat += 4;
        paper += 4;

        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);

        // Задача 3

        dog -= 3.5;
        cat -= 1.6;
        paper -= 7639;

        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);

        // Задача 4

        var friend = 19;
        System.out.println(friend);

        friend += 2;
        System.out.println(friend);

        friend /= 7;
        System.out.println(friend);

        // Задача 5

        var frog = 5;
        System.out.println(frog);

        frog *= 10;
        System.out.println(frog);

        frog /= 3.5;
        System.out.println(frog);

        frog += 4;
        System.out.println(frog);

        // Задача 6

        var firstBoxer = 78.2;
        var secondBoxer = 82.7;

        System.out.println(firstBoxer + secondBoxer);
        System.out.println(firstBoxer - secondBoxer);

        // Задача 7

        System.out.println(Math.max(firstBoxer, secondBoxer) % Math.min(firstBoxer, secondBoxer));

        // Задача 8

        System.out.println("Всего работников в компании — " + 640 / 8 + " человек");
        System.out.println("Если в компании работает " + (640 / 8 + 94) + " человек, то всего " + ((640 / 8 + 94) * 8) + "часов работы может быть поделено между сотрудниками");


    }
}
