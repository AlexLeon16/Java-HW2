public class Main {
    public static void main(String[] args) {

        int ticket = 13676; // цена билета
        int rublesPerMile = 20; // стоимость 1 мили

        // Расчет бонусных миль
        int bonusMiles = ticket / rublesPerMile;
        // Вывод результата
        System.out.println("За купленный билет стоимостью " + ticket + " рублей");
        System.out.println("Вам начислено " + bonusMiles + " бонусных миль");

    }
}