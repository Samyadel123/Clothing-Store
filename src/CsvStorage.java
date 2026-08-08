import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class CsvStorage {


    public void saveProducts(List<ClothingProduct> products, String filePath) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (ClothingProduct product : products) {
                String line = product.getId() + ","
                        + product.getName() + ","
                        + product.getCategory();
                writer.write(line);
                writer.newLine();
            }
        }
    }

    // your turn: saveSkus(List<SKU> skus, String filePath)
    public void saveSkus(List<SKU> skus, String filePath) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (var sku : skus) {
                String line = sku.getId() + ","
                        + sku.getProduct().getId() + ","
                        + sku.getSize() + ","
                        + sku.getColor() + ","
                        + sku.getBrand() + ","
                        + sku.getPrice() + ","
                        + sku.getQuantity();
                writer.write(line);
                writer.newLine();
            }
        }
    }

    // your turn: loadProducts(String filePath) -> List<ClothingProduct>, throws IOException
    public List<ClothingProduct> loadProducts(String filePath) throws IOException {
        List<ClothingProduct> products = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] items = line.split(",");
                //ID
                UUID id = UUID.fromString(items[0]);
                //name
                String name = items[1];
                //Category
                Category category = Category.valueOf(items[2]);
                products.add(ClothingProduct.fromCsv(id, name, category));
            }
        }
        return products;
    }

    // your turn: loadSkus(String filePath, Map<UUID, ClothingProduct> productsById) -> List<SKU>, throws IOException
    public List<SKU> loadSkus(String filePath, Map<UUID, ClothingProduct> productById) throws IOException, InvalidQuantityException {
        List<SKU> skus = new ArrayList<>();
        //TODO: implement the retrieval logic
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] items = line.split(",");
                UUID id = UUID.fromString(items[0]);
                UUID productId = UUID.fromString(items[1]);
                Size size = Size.valueOf(items[2]);
                Color color = Color.valueOf(items[3]);
                String brand = items[4];
                double price = Double.parseDouble(items[5]);
                int quantity = Integer.parseInt(items[6]);
                ClothingProduct product = productById.get(productId);
                SKU sku = SKU.fromCsv(id, size, color, brand, price, quantity);
                product.addVariant(sku);
                skus.add(sku);
            }
        }
        return skus;
    }

}