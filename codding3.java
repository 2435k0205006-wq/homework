import java.util.*;

public class codding3 {
    public static void main(String[] args) {
        int second = 5; // количество характеристик
        int[] student = new int[second];

        String student_name = "Bayel";
        String[] info_std = {"age", "width", "height", "year", "money"};

        Scanner sc = new Scanner(System.in);

        System.out.println("Введите данные для " + student_name + ":");
        for (int j = 0; j < second; j++) {
            System.out.print(info_std[j] + " = ");
            student[j] = sc.nextInt();
        }

        System.out.println("\nИнформация о " + student_name + ":\n");
        for (int j = 0; j < second; j++) {
            System.out.println(info_std[j] + " = " + student[j]);
        }

        sc.close();
    }
}
