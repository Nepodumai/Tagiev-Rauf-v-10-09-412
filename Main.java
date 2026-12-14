public class Main {
    public static void main(String[] args) {
        Catalog catalog = new Catalog();

        Product p1 = new Product("001", "Хлеб", "Продукты", 6000, 10);
        Product p2 = new Product("002", "Молоко", "Продукты", 9000, 5);
        Product p3 = new Product("003", "Сыр", "Продукты", 30000, 0);
        Product p4 = new Product("004", "Мыло", "Для дома", 12000, 8);
        Product p5 = new Product("005", "Губка", "Для дома", 5000, 12);

        catalog.add(p1);
        catalog.add(p2);
        catalog.add(p3);
        catalog.add(p4);
        catalog.add(p5);

        System.out.println("Все товары: " + catalog.getAll());
        System.out.println("Поиск 002: " + catalog.findBySku("002"));
        System.out.println("Продукты в наличии: " + catalog.namesInStock("Продукты"));
        System.out.println("По категориям: " + catalog.groupByCategory());
        System.out.println("Удалён 005: " + catalog.remove("005"));
        System.out.println("После удаления: " + catalog.getAll());

        try {
            new Product("006", "Чай", "Продукты", -100, 1);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка данных: " + e.getMessage());
        }

        try {
            catalog.add(p1);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка добавления: " + e.getMessage());
        }
    }
}
