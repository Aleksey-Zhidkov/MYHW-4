public class Main {
    public static void main(String[] args) {
        BonusService service = new BonusService(); // Конструктор без аргументов
        long expected = 150;
        long actual = service.calculate(5_000, true); // Передача суммы и флага регистрации в метод
        System.out.println(expected + " == ? == " + actual);
    }
}

