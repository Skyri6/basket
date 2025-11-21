public class Main {
    public static void main(String[] args) {
        Basket basket = new Basket();
        basket.add("Milk", 40);
        basket.add("clen", 50, 1, 10);
        basket.add("cow", 100, 1, 50);

        System.out.println(Basket.getTotalBasketsPrice());
        System.out.println(Basket.getTotalBasketsCount());
        System.out.println(Basket.midPrice());
    }
}
