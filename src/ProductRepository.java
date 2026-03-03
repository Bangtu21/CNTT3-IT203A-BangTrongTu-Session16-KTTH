import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ProductRepository implements IRepository<Product> {

    ArrayList<Product> product = new ArrayList<>();
    HashMap<String, Product> mapProduct = new HashMap<>();

    @Override
    public boolean add(Product item) {
        if (mapProduct.containsKey(String.valueOf(item.getId()))){
            return false;
        }
        product.add(item);
        mapProduct.put(String.valueOf(item.getId()), item);
        return true;
    }

    @Override
    public boolean removeById(String id) {
        if (!mapProduct.containsKey(id)){
            return false;
        }
        Product product1 = mapProduct.get(id);
        product.remove(product1);
        mapProduct.remove(id);
        return true;
    }

    @Override
    public Product findById(String id) {
        return mapProduct.get(id);
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(product);
    }
}
