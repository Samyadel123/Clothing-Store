import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Inventory {
    private List<ClothingProduct> products = new ArrayList<>();

    public void addProduct(ClothingProduct product) {
        products.add(product);
    }

    public List<ClothingProduct> getProducts() {
        return Collections.unmodifiableList(products);
    }

    public void addSkuToProduct(ClothingProduct product, SKU sku) {
        product.addVariant(sku);
    }
}