package org.example;


import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {

        String str = "Иванов Иван; Адрес: г. Киев, ул. Шевченко, 12, кв. 45; " +
                "Телефон: +380 67 123 45 67; Email: ivanov.ivan@gmail.com" +
                "\n" +
                "Петрова Анна; Адрес: г. Львов, ул. Франко, 8, кв. 21; " +
                "Телефон: +380 50 987 65 43; Email: petrova.anna@yahoo.com" +
                "\n" +
                "Сидоренко Олег; Адрес: г. Одесса, ул. Дерибасовская, 5, кв. 10; " +
                "Телефон: +380 93 456 78 90; Email: sydorenko.oleg@ukr.net";

        String str2 = "aaabbbcccaa$bbcc";

        System.out.println(str2);

        Pattern pattern1 = Pattern.compile("^cc$");
        Matcher matcher = pattern1.matcher(str2);

        System.out.println("==============================");

        while (matcher.find()) {
            System.out.println(matcher.start() + "   -   " + matcher.group());
        }
    }
}