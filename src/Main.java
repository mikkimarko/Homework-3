//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int var1 = 10000;
        System.out.println("Значение переменной " + "var1" + " с типом" + " int " +"равно " + var1);
        byte var2 = 120;
        System.out.println("Значение переменной " + "var2" + " с типом" + " byte " +"равно " + var2);
        short var3 = 500;
        System.out.println("Значение переменной " + "var3" + " с типом" + " short " +"равно " + var3);
        long var4 = 15000L;
        System.out.println("Значение переменной " + "var4" + " с типом" + " long " +"равно " + var4);
        float var5 = 3.5f;
        System.out.println("Значение переменной " + "var5" + " с типом" + " float " +"равно " + var5);
        double var6 = 4.367;
        System.out.println("Значение переменной " + "var6" + " с типом" + " double " +"равно " + var6);

        float oneV = 27.12f;
        System.out.println( );
        System.out.println(oneV);
        long twoV = 987678965549L;
        System.out.println(twoV);
        float threeV = 2.786f;
        System.out.println(threeV);
        short fourV = 569;
        System.out.println(fourV);
        short fiveV = -159;
        System.out.println(fiveV);
        short sixV = 27897;
        System.out.println(sixV);
        byte sevenV = 67;
        System.out.println(sevenV);

        byte LP_Students = 23;
        byte AS_Students = 27;
        byte EA_students = 30;
        short allPaper = 480;
        int paperPerStudent = allPaper / (LP_Students + AS_Students + EA_students);
        System.out.println("На каждого ученика рассчитано " + paperPerStudent + " листов бумаги.");

        byte productivity = 16;
        byte time = 2;
        int productivityInOneMinute = productivity/time;
        short minInHour = 60;
        short hoursInDay = 24;
        byte min20 = 20;
        int day = hoursInDay * minInHour;
        int day3 = day * 3;
        int month = day * 30;
        System.out.println( );
        System.out.println("За 20 минут машина произвела " + min20 * productivityInOneMinute + " штук бутылок." );
        System.out.println("За сутки машина произвела " + day * productivityInOneMinute + " штук бутылок." );
        System.out.println("За 3 дня машина произвела " + day3 * productivityInOneMinute + " штук бутылок." );
        System.out.println("За месяц машина произвела " + month * productivityInOneMinute + " штук бутылок." );

        int allPaint = 120;
        int whitePaintInOneClass = 2;
        int brownPaintInOneClass = 4;
        int allPaintInOneClass = whitePaintInOneClass + brownPaintInOneClass;
        int quantityClasses = allPaint / allPaintInOneClass;
        int quantityWhitePaint = quantityClasses * whitePaintInOneClass;
        int quantityBrownPaint = quantityClasses * brownPaintInOneClass;
        System.out.println( );
        System.out.println("В школе, где " + quantityClasses + " классов, нужно " + quantityWhitePaint + " банок белой краски и " + quantityBrownPaint + " банок коричневой краски.");

        double banana = 80;
        double milk = 105;
        double vanillaIceCream = 100;
        double egg = 70;
        double totalWeight = (banana * 5) + (milk * 2) + (vanillaIceCream * 2) + (egg * 4);
        double kg = 1000;
        double totalKg = totalWeight/ kg;
        System.out.println( );
        System.out.println("Вес такого спортзавтрака будет состалять " + totalWeight + " грамм или " + totalKg + " килограмм.");

        int weightToLose = 7;
        int losePerDay1 = 250;
        int losePerDay2 = 500;
        weightToLose = weightToLose * 1000;
        int result1 = weightToLose / losePerDay1;
        int result2 = weightToLose / losePerDay2;
        int midResult = (result1 + result2) / 2;
        System.out.println( );
        System.out.println("Если спортсмен будет худеть на 250 грамм в день, то сбросит за " + result1 + " дней, если на 500 грамм, то сбросит за " + result2 + " дней, в среднем чтобы сбросить может потребоваться " + midResult + " день.");

        double raisePercentage = 0.1;
        double mary = 67760;
        double den = 83690;
        double kris = 76230;
        double maryNewSalary = (mary * raisePercentage) + mary;
        double denNewSalary = (den * raisePercentage) + den;
        double krisNewSalary = (kris * raisePercentage) + kris;
        double maryYearSalary = (maryNewSalary * 12) - (mary * 12);
        double denYearSalary = (denNewSalary * 12) - (den * 12);
        double krisYearSalary = (krisNewSalary * 12) - (kris * 12);
        System.out.println( );
        System.out.println("Маша теперь получает " + maryNewSalary + " рублей. Годовой доход вырос на " + maryYearSalary + " рублей.");
        System.out.println("Денис теперь получает " + denNewSalary + " рублей. Годовой доход вырос на " + denYearSalary + " рублей.");
        System.out.println("Кристина теперь получает " + krisNewSalary + " рублей. Годовой доход вырос на " + krisYearSalary + " рублей.");













    }
}