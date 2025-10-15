//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Задача №  1

        int age = 10;
        if (age >= 18) {
            System.out.println("Вам 18 или более  лет, Вы совершеннолетний ");
        }
        if (age < 18) {
            System.out.println("Вам меньше 18 лет, Вы не достигли совершеннолетия, нужно немного подождать ");
        }
        // Задача № 2
        {
            int temp = 5;
            if (temp <= 5) {
                System.out.println("На улице " + temp + " градуса , нужно надеть шапку ");
            }
            if (temp > 5) {
                System.out.println("На улице " + temp + " градусов, шапку одевать не надо ");
            }
            //Задача № 3
            {
                int speed = 60;
                if (speed > 60) {
                    System.out.println("Скорость  " + speed + "  км/ч, прийдётся заплатить штраф");
                }

                if (speed <= 60) {
                    System.out.println("Скорость " + speed + " км/ч,  можно ездтить спокойно");
                }
                // Задача № 4
                {
                    int age1 = 4;
                    if (age1 >= 2 && age1 <= 6) {
                        System.out.println("Ваш возраст  равен " + age1 + " годам, Вам надо ходить в садик");
                    }
                    if (age1 >= 7 && age1 <= 17) {
                        System.out.println("Ваш возраст  равен " + age1 + " годам, Вам надо ходить в школу");
                    }
                    if (age1 >= 18 && age1 <= 24) {
                        System.out.println("Ваш возраст равен " + age1 + " годам, Вам надо ходить в Университет");
                    }
                    if (age1 > 24) {
                        System.out.println("Ваш возраст  равен " + age1 + " годам, Вам надо ходить на работу");
                    }
                    // Задача № 5
                    {
                       int age2 = 2;
                       if (age2 <= 5) {
                           System.out.println("Ваш возраст равен " + age2 + " годам, Вы не можете кататься на атракционе");
                       }
                       if (age2 > 5 && age2 <= 14) {
                           System.out.println("Ваш возраст равен " + age2 + " годам, Вы можете кататься на атракционе в сопровождении взрослого");
                       }
                       if (age2 > 14) {
                           System.out.println("Ваш возраст равен " + age2 + " годам, Вы можете кататься на атракционе без сопровождения взрослого");
                       }
                       // Задача № 6
                        {
                            int people = 103;
                            if (people <= 60) {
                                System.out.println("В вагоне есть свободные сидячие места ");
                            }
                            else if (people > 60 && people <= 102) {
                                System.out.println("В вагоне есть свободные стоячие места");
                            }
                            else {
                                System.out.println("Вагон заполнен, свободых мест нет");
                            }
                            // Задача № 7
                            {
                                int one = 210;
                                int two = 4;
                                int three = 280;
                                if (one > two && one > three) {
                                    System.out.println(one);
                                }
                                else if (two > three) {
                                    System.out.println(two);
                                }
                                else {
                                    System.out.println(three);
                                }
                            }
                                }

                            }
                            }
                        }
                       }
                    }
                }





