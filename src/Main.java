import java.util.*;


public class Main {


    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Map<Address, Integer> costPerAddress = new HashMap<>();

        Address moscow = new Address("Россия", "Москва");
        Address spb = new Address("Россия", "Санкт-Петербург");
        Address tver = new Address("Россия", "Тверь");
        Address minsk = new Address("Беларусь", "Минск");
        Address grodno = new Address("Беларусь", "Гродно");
        Address brest = new Address("Беларусь", "Брест");
        Address berlin = new Address("Германия", "Берлин");
        Address paris = new Address("Франция", "Париж");
        Address lyon = new Address("Франция", "Лион");

        costPerAddress.put(moscow, 150);
        costPerAddress.put(spb, 100);
        costPerAddress.put(tver, 50);

        int totalSum = 0;

        Set<String> uniqueCountries = new HashSet<>();

        while (true) {
            System.out.println("Введите страну (или 'end'): ");
            String country = scanner.nextLine();
            if ("end".equalsIgnoreCase(country)) break;

            System.out.println("Введите город: ");
            String city = scanner.nextLine();

            System.out.println("Введите вес (кг): ");
            int weight = scanner.nextInt();
            scanner.nextLine();

            Address userAddress = new Address(country, city);

            if (costPerAddress.containsKey(userAddress)) {
                int pricePerKg = costPerAddress.get(userAddress);
                int currentOrderCost = pricePerKg * weight;
                totalSum += currentOrderCost;

                uniqueCountries.add(country);

                System.out.println("Стоимость этой доставки: " + currentOrderCost + " руб.");
                System.out.println("Общая сумма всех заказов: " + totalSum + " руб.");
                System.out.println("Количество уникальных стран: " + uniqueCountries.size());
            } else {
                System.out.println("Такой адрес не обслуживается!");
            }

        }

    }

}


