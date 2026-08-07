//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws  InvalidQuantityException {
    var sku1 = new SKU(Color.BLACK, Size.L, "myLove", 10.0, 1);
    var sku2 = new SKU(Color.BLACK, Size.L, "myLove", 10.0, 1);
    IO.println(sku1.equals(sku2));

}
