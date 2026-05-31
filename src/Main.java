public class Main {
    public static void main(String[] args)
    {
        /// Задача 1
        System.out.println("Задача 1");
        var dog = 8.0;
        var cat = 3.6;
        var paper = 763789;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);


        /// Задача 2
        System.out.println("Задача 2");
        dog = dog + 4;
        cat = cat + 4;
        paper = paper + 4;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);


        /// Задача 3
        System.out.println("Задача 3");
        dog = dog - 3.5;
        cat = cat - 1.6;
        paper = paper - 7639;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);


        /// Задача 4
        System.out.println("Задача 4");
        var friend = 19;
        System.out.println(friend);
        friend = friend + 2;
        System.out.println(friend);
        friend = friend / 7;
        System.out.println(friend);


        /// Задача 5
        System.out.println("Задача 5");
        var frog = 3.5;
        System.out.println(frog);
        frog = frog * 10;
        System.out.println(frog);
        frog = frog / 3.5;
        System.out.println(frog);
        frog = frog + 4;
        System.out.println(frog);


        /// Задача 6
        System.out.println("Задача 6");
        var m1 = 78.2;
        var m2 = 82.7;
        System.out.println("Общий вес бойцов " + (m1 + m2));
        var dif = m1 - m2;
        if (dif < 0)
        {
            dif = m2 - m1;
        }
        System.out.println("Разница между массами бойцов " + dif);


        /// Задача 7
        System.out.println("Задача 7");
        if (m1 < m2)
        {
            System.out.println(m2 % m1);
        }
        else  System.out.println(m1 % m2);


        /// Задача 8
        System.out.println("Задача 8");
        var t = 640;
        var t1 = 8;
        var stuff = t / t1;
        System.out.println("Всего работников в компании — " + stuff + " человек");
        stuff = stuff + 94;
        t = stuff * 8;
        System.out.println("Если в компании работает " + stuff + " человек, то всего " + t + " часов работы может быть поделено между сотрудниками");
    }
}