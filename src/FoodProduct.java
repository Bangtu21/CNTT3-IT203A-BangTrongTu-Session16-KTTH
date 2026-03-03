public class FoodProduct extends Product {
    private int discountPercent;

    public FoodProduct(int id, String name, double price, int discountPercent) {
        super(id, name, price);
        this.discountPercent = discountPercent;
    }

    public int getDiscountPercent() {
        return discountPercent;
    }

    public void setDiscountPercent(int discountPercent) {
        this.discountPercent = discountPercent;
    }

    @Override
    public double calculateFinalPrice(){
        return getPrice() - (getPrice() * discountPercent/100);
    }

    @Override
    public void displayInfo(){
        System.out.printf("ID: %d | Name: %s | Price: %.0f | Percent: %d\n", getId(), getName(), getPrice(), getDiscountPercent());

    }
}
