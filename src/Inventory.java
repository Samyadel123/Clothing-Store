import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Inventory {

    //TODO:Refactor this code so it use the Repo of products
    //NOTE: the Inventory dosn't care about how the Products are beaning handled (in memory,CSV,DB)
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

//    public boolean updateProduct(ClothingProduct product,String name,Category category){
//        // check if product exites
//        for(var prod:this.products){
//            if(prod.equals(product)){
//                // perform the update
//                prod.setCategory(category);
//                prod.setName(name);
//                return true;
//            }
//        }
//        return false;
//    }

    public boolean updateProduct(ClothingProduct product, String name, Category category) {
        if (!products.contains(product)) {
            return false;
        }
        product.setName(name);
        product.setCategory(category);
        return true;
    }

    //    public ClothingProduct removeSkuFromProduct(ClothingProduct product,SKU variety){
//        // how to mutate the internal state (mutable references' problem)
//        List<SKU> skus = product.getVariants();
//        skus.remove(variety);
//        var NewProd = new ClothingProduct(product.getName(),product.getCategory());
//        for(var sku:skus)
//            NewProd.addVariant(sku);
//        // remove old product from list
//        this.removeProduct(product);
//        this.addProduct(NewProd);
//        return NewProd;
//    }
    public void removeSkuFromProduct(ClothingProduct product, SKU sku) {
        product.removeVariant(sku);
    }

    public void removeProduct(ClothingProduct product) {
        product.clearVariants();
        products.remove(product);
    }

    // what should be the pramters of this one
    public boolean updateSku(ClothingProduct product, SKU variant,
                             Size size, Color color, double price,
                             int quantity, String brand) throws  InvalidQuantityException {
        if (!product.getVariants().contains(variant)) {
            return false;
        }
        variant.setSize(size);
        variant.setColor(color);
        variant.setPrice(price);
        variant.setQuantity(quantity);
        variant.setBrand(brand);
        return true;
    }

    public List<ClothingProduct> findProductByName(String name) {
        return products.stream().
                filter(p -> p.getName().equals(name)).
                collect(Collectors.toList());
    }

    public List<ClothingProduct> findProductsByCategory(Category category) {
        return products.stream().
                filter(p -> p.getCategory() == category).
                collect(Collectors.toList());
    }

    public List<SKU> findSkuBySize(ClothingProduct product, Size size) {
        return product.getVariants().
                stream().
                filter(v -> v.getSize() == size).
                collect(Collectors.toList());
    }

    public List<SKU> findSkuByColor(ClothingProduct product, Color color) {
        return product.getVariants().
                stream().
                filter(v -> v.getColor() == color).
                collect(Collectors.toList());
    }

}