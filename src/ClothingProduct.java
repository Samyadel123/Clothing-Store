import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class ClothingProduct {
    private String name;
    private Category category;
    //TODO:add ID row using UUID
    private final UUID id;
    // list of SKU
    private List<SKU> variants = new ArrayList<>();

    public UUID getId() {
        return id;
    }

    public ClothingProduct(String name, Category category) {
        this.name = name;
        this.category = category;
        this.id = UUID.randomUUID();
    }
    public void addVariant (SKU variant){
        variants.add(variant);
        variant.setProduct(this);
    }
    // i want no one to use this constructor
    private ClothingProduct(Category category, String name, UUID id) {
        this.category = category;
        this.name = name;
        this.id = id;
    }
    // static factory method
    public static ClothingProduct fromCsv(UUID id, String name, Category category) {
        return new ClothingProduct(category,name,id);
    }
        // inside ClothingProduct
    public void removeVariant(SKU variant) {
        variants.remove(variant);
        variant.setProduct(null);
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public List<SKU> getVariants() {
        return Collections.unmodifiableList(variants);
    }

    public void clearVariants() {
        for (SKU sku : variants) {
            sku.setProduct(null);
        }
        variants.clear();
    }
}
