public class Basket {

    private static int count = 0;
    private String items = "";
    private static int totalPrice = 0;
    private int limit;
    private double totalWeight = 0.0;

    private static int totalBasketsCount = 0;
    private static int totalBasketsPrice = 0;

    private static void totalBasket (int price, int count) {
        totalBasketsPrice = totalBasketsPrice + price;
        totalBasketsCount = totalBasketsCount + count;
    }

    public static int getTotalBasketsPrice() {
        return totalBasketsPrice;
    }

    public static int getTotalBasketsCount() {
        return totalBasketsCount;
    }

    public static double midPrice() {
        double i = Basket.totalBasketsCount;
        double j = Basket.totalBasketsPrice;
        return j/i ;
    }


    public Basket() {
        increaseCount(1);
        items = "Список товаров:";
        this.limit = 1000000;
    }

    public Basket(int limit) {
        this();
        this.limit = limit;
    }

    public Basket(String items, int totalPrice) {
        this();
        this.items = this.items + items;
        this.totalPrice = totalPrice;
    }

    public static int getCount() {
        return count;
    }

    public static void increaseCount(int count) {
        Basket.count = Basket.count + count;
    }

    public void add(String name, int price, int count, double weight) {
        boolean error = false;
        if (contains(name)) {
            error = true;
        }

        if (totalPrice + count * price >= limit) {
            error = true;
        }

        if (error) {
            System.out.println("Error occured :(");
            return;
        }
        totalBasket(price, count);

        items = items + "\n" + name + " - " +
                count + " шт. - " + price;
        totalPrice = totalPrice + count * price;
        totalWeight = totalWeight + weight;
    }

    public double getTotalWeight() {
        return totalWeight;
    }

    public void add(String name, int price) {
        add(name, price, 1);
    }

    public void add(String name, int price, int count) {
        add(name, price, count, 0);
    }

    public void clear() {
        items = "";
        totalPrice = 0;
    }

    public static int getTotalPrice() {
        return totalPrice;
    }

    public boolean contains(String name) {
        return items.contains(name);
    }

    public void print(String title) {
        System.out.println(title);
        if (items.isEmpty()) {
            System.out.println("Корзина пуста");
        } else {
            System.out.println(items);
            System.out.println("obshaya stoimost " + totalPrice);
            System.out.println("obshiy ves " + totalWeight);
        }
    }

    public void print() {
        print("");
    }
}


