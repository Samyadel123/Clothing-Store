import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ClothingProduct {
    private String name;
    private Category category;
    //TODO:add ID row using UUID

    // list of SKU
    private List<SKU> variants = new ArrayList<>();


    public void addVariant (SKU variant){
        variants.add(variant);
        variant.setProduct(this);
    }
    // inside ClothingProduct
    public void removeVariant(SKU variant) {
        variants.remove(variant);
        variant.setProduct(null);
    }
    public ClothingProduct(String name, Category category) {
        this.name = name;
        this.category = category;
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
