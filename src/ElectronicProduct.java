public class ElectronicProduct extends Product{
    private int warrantyMonths;

    public ElectronicProduct(int id, String name, double price, int warrantyMonths) {
        super(id, name, price);
        this.warrantyMonths = warrantyMonths;
    }

    public int getWarrantyMonths() {
        return warrantyMonths;
    }

    public void setWarrantyMonths(int warrantyMonths) {
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public double calculateFinalPrice(){
        if (warrantyMonths > 12){
            return getPrice() + 1000000;
        }
        return getPrice();
    }

    @Override
    public void displayInfo(){
        System.out.printf("ID: %d | Name: %s | Price: %.0f | Warranty: %d\n", getId(), getName(), getPrice(), getWarrantyMonths());

    }
}
