public class Main {
    public static void main(String[] args) {

        Person mom = new PersonBuilder()
                .setName("Анна")
                .setSurname("Вольф")
                .setAge(31)
                .setAddress("Сидней")
                .build();

        System.out.println("Мать создана: " + mom);


        Person son = mom.newChildBuilder()
                .setName("Антошка")
                .build();

        System.out.println("Сын создан: " + son);
        System.out.println("У " + mom.getName() + " есть сын, " + son.getName());


        System.out.println("\n--- Демонстрация методов ---");
        System.out.println("Возраст матери известен: " + mom.hasAge());
        System.out.println("Возраст сына известен: " + son.hasAge());
        System.out.println("Адрес матери известен: " + mom.hasAddress());


        son.setAddress("Мельбурн");
        System.out.println("Новый адрес сына: " + son.getAddress());


        mom.happyBirthday();
        System.out.println("Матери исполнилось: " + mom.getAge().getAsInt() + " лет");


        System.out.println("\n--- Обработка исключений ---");

        try {
            new PersonBuilder().build();
        } catch (IllegalStateException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        try {
            new PersonBuilder()
                    .setName("Тест")
                    .setSurname("Тестов")
                    .setAge(-100)
                    .build();
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        try {
            new PersonBuilder()
                    .setName("")
                    .setSurname("Тестов")
                    .setAge(25)
                    .build();
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
