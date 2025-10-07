import java.util.Random;

public class codding5 {
    public static void main(String[] args) {
        String[] names = {"Bayel", "Nurislam", "Belel", "Gulbayra", "Shain", "Aynazik", "Zyyra", "Bektur", "Bilimbay", "Musa"};
        String[] greeting = {"merhaba", "hello", "kanday", "privet", "zdravstvuy", "nihayma", "hallo", "monjur", "assalamyaleykum", "konuchua"};

        Random random = new Random();

        for (String name : names) {
            // Выбираем случайное приветствие для текущего имени
            String randomGreeting = greeting[random.nextInt(greeting.length)];
            System.out.println(name + " - " + randomGreeting);
        }
    }
}
