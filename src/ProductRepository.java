import java.util.*;

public class ProductRepository implements Repository<ClothingProduct> {
    List<ClothingProduct> products = new ArrayList<>();

    @Override
    public void add(ClothingProduct item) {
        products.add(item);
    }

    @Override
    public void remove(UUID id) throws ItemNotFoundException {
        ClothingProduct item = this.findById(id);
        item.clearVariants();
        products.remove(item);
    }

    @Override
    public ClothingProduct findById(UUID id) throws ItemNotFoundException {
        return products.stream().
                filter(p -> p.getId().equals(id)).
                findFirst().
                orElseThrow(() -> new ItemNotFoundException("No product with id " + id));

    }

    @Override
    public List<ClothingProduct> getAll() {
        return Collections.unmodifiableList(products);
    }
}
