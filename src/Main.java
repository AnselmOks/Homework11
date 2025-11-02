import java.time.LocalDate;

public class Main {

    public static void checkLeapYear(int year) {

        if (year < 1584) {
            System.out.println("Год " + year + " не является високосным");
        } else if ((year % 400 == 0) || ((year % 4 == 0) && (year % 100 != 0))) {
            System.out.println("Год " + year + " является високосным");
        } else {
            System.out.println("Год " + year + " не является високосным");
        }

    }

    public static void selectVersion(int clientOS, int clientDeviceYear) {

        if (clientOS != 0 && clientOS != 1) return;

        int currentYear = LocalDate.now().getYear();

        if (clientOS == 0 && clientDeviceYear < currentYear) {
            System.out.println("Установите облегченную версию приложения для iOS по ссылке");
        } else if (clientOS == 0 && clientDeviceYear >= currentYear) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if (clientOS == 1 && clientDeviceYear < currentYear) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке");
        } else {
            System.out.println("Установите версию приложения для Android по ссылке");
        }

    }

    public static int calcDeliveryDays(int deliveryDistance) {

        int calcDeliveryDays;

        if (deliveryDistance <= 20) {
            calcDeliveryDays = 1;
        } else if (deliveryDistance > 20 && deliveryDistance <= 60) {
            calcDeliveryDays = 2;
        } else if (deliveryDistance > 60 && deliveryDistance <= 100) {
            calcDeliveryDays = 3;
        } else {
            calcDeliveryDays = -1;
        }

        return calcDeliveryDays;

    }

    public static void main(String[] args) {

        //Задача 1
        int year = 2021;
        checkLeapYear(year);

        //Задача 2
        selectVersion(1, 2025);

        //Задача 3
        int deliveryDistance = 95;
        int deliveryDays = calcDeliveryDays(deliveryDistance);
        if (deliveryDays == -1)
            System.out.println("Доставки нет");
        else
            System.out.println("Потребуется дней: " + deliveryDays);

    }
}