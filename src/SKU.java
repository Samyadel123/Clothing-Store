public class SKU {
    private Size size;
    private Color color;
    private String brand;
    private double price;
    private int quantity;
    private ClothingProduct product;

    public ClothingProduct getProduct() {
        return product;
    }

    public SKU(Color color, Size size, String brand, double price, int quantity) {
        this.color = color;
        this.size = size;
        this.brand = brand;
        this.price = price;
        if(quantity>0) {
            this.quantity = quantity;
        }
        else {
            this.quantity = 0;
        }
    }

    public Size getSize() {
        return size;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public void setSize(Size size) {
        this.size = size;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            this.quantity = 0;
        } else {
            this.quantity = quantity;
        }
    }

         void setProduct(ClothingProduct clothingProduct){
        this.product = clothingProduct;
    }
}
