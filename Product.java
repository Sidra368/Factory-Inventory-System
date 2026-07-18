import java.util.HashMap;

public class Product {
    private int product_ID;
    private static int idP = 1;
    private String nameOfProduct;
    HashMap<Item, Integer> map = new HashMap<>();
    private int amountOfProduct;

    public Product(String name , Item item , int quantityOfItem) {
        map.put(item , quantityOfItem);
        this.product_ID = idP++;
        this.nameOfProduct = name;
    }

    public int getProduct_ID() {
        return product_ID;
    }

    public String getName() {
        return nameOfProduct;
    }

    public void setName(String name) {
        this.nameOfProduct = name;
    }

    @Override
    public String toString() {
        return " { " + "product_ID=" + product_ID + ", nameOfProduct=" + nameOfProduct + ", map=" + map + '}';
    }

    public HashMap<Item, Integer> getMap() {
        return map;
    }

    public int getAmountOfProduct() {
        return amountOfProduct;
    }

    public void setAmountOfProduct(int AmountOfProduct) {
        this.amountOfProduct = AmountOfProduct;
    }

    public void addItem(Item item, int quantity) {
        map.put(item, quantity);
    }


}
