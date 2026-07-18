public class Item {
    private int item_ID;
    private static int idI = 1;
    private String nameOfItem;
    private String category;
    private float price;
    private int quantityAv;
    private int minimum;

    public Item(String name, String category, float price, int quantityAv, int minimum) {
        this.item_ID = idI++;
        this.nameOfItem = name;
        this.category = category;
        this.price = price;
        try {
            if (quantityAv < 0) throw new IllegalArgumentException();
            this.quantityAv = quantityAv;
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            ExceptionLogger.logException(e);
        }
        this.minimum = minimum;

    }

    public int getitem_ID() {
        return item_ID;
    }

    public void setitem_ID(int item_ID) {
        this.item_ID = item_ID;
    }

    public String getName() {
        return nameOfItem;
    }

    public void setName(String name) {
        this.nameOfItem = name;
    }

    public String getCategory() {
        return category;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public int getQuantityAv() {
        return quantityAv;
    }

    public void setQuantityAv(int quantityAv) {
        this.quantityAv = quantityAv;
    }

    public int getMinimum() {
        return minimum;
    }

    public void setMinimum(int minimum) {
        this.minimum = minimum;
    }

    @Override
    public String toString() {
        return "{" + "item_ID=" + item_ID + " , name=  " + nameOfItem + " , category= " + category + " , price= " + price + ",  quantityAv=  " + quantityAv + " , minimum= " + minimum + '}' + "\n";
    }

    public boolean checkedQuantity(int amount) {
        if (this.quantityAv < amount)
            return false;
        return true;
    }

    public void changeQuantity(int amount) {
        try {
            if (quantityAv < minimum || quantityAv == 0) {
                throw new IllegalArgumentException("watch out , the item " + nameOfItem + " has become an insufficient quantity ");
            }
        } catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
            ExceptionLogger.logException(ex);
        }
        this.quantityAv -= amount;
    }

}
