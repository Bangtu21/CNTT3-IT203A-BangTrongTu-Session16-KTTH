//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        IRepository<Product> productIRepository = new ProductRepository();

        Product food1 = new FoodProduct(1, "Bánh kem", 300000, 5);
        Product food2 = new FoodProduct(2, "Bún chả", 45000, 10);
        Product electronic1 = new ElectronicProduct(3, "Máy tính", 154000000, 12);
        Product electronic2 = new ElectronicProduct(4, "Laptop", 81000000, 6);

        productIRepository.add(food1);
        productIRepository.add(food2);
        productIRepository.add(electronic1);
        productIRepository.add(electronic2);


    }
}