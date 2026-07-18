import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Factory {
    private ArrayList<Item> items;
    private ArrayList<Product> products = new ArrayList<>();
    private ArrayList<ProductLine> productLines;

    public Factory() {
        this.items = new ArrayList<>();
        this.productLines = new ArrayList<>();
        InventoryReading read = new InventoryReading("items.csv");
        read.readingTheFileStatus(this);
    }

    public void setItems(ArrayList<Item> items) {
        this.items = items;
    }

    public ArrayList<Item> getItems() {
        return items;
    }

    public ArrayList<ProductLine> getProductLines() {
        return productLines;
    }

    public ArrayList<Product> getProducts() {
        return products;
    }

    @Override
    public String toString() {
        return "{" +
                "items=" + items +
                ", products=" + products +
                ", productLines=" + productLines +
                '}';
    }

    public void printer() {
        System.out.println(items);
    }

    public boolean findItem(String name) {
        try {
            for (Item item : items) {
                if (item.getName().equalsIgnoreCase(name))
                    return true;
            }
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
            ExceptionLogger.logException(e);
        }
        return false;
    }

    public boolean checkedItem(Item item, int required) {
        if (item.checkedQuantity(required)) {
            if (findItem(item.getName())) {
                return true;
            }
        }
        return false;
    }

    public synchronized boolean canReserve(Task task) {
        try {
            for (Map.Entry<Item, Integer> i : task.getProduct().getMap().entrySet()) {
                int required = i.getValue() * task.getinNeedQuant();
                Item ite = i.getKey();
                if (!checkedItem(ite, required))
                    return false;
            }
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
            ExceptionLogger.logException(e);
            return false;
        }
        return true;
    }

    public synchronized boolean reservedItem(Task task) {
        try {
            for (Map.Entry<Item, Integer> i : task.getProduct().getMap().entrySet()) {
                int required = i.getValue() * task.getinNeedQuant();
                Item ite = i.getKey();
                ite.changeQuantity(required);
                task.getReservedItem().put(ite, required);
            }
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
            ExceptionLogger.logException(e);
        }
        return true;
    }

    public void completedTask(Task task) {
        task.setRunning(false);
        task.setCompleted(true);
        System.out.println("the task is complete and the product will be add to the inventory !");
        if (task.isCompleted()) {
            addProduct(task.getProduct(), task.getinNeedQuant());
            System.out.println("the product have been added to the warehouse !  ");
        }
    }

    public synchronized void startTask(Task task) {
        if (canReserve(task)) {
            if (reservedItem(task)) {
                System.out.println("Your reservation has been completed successfully");
                task.setRunning(true);
                System.out.println("Task running !");
                try {
                    Thread.sleep(10000);
                } catch (InterruptedException ex) {
                    Logger.getLogger(Task.class.getName()).log(Level.SEVERE, null, ex);
                    ExceptionLogger.logException(ex);
                }
                completedTask(task);
            }
        } else
            System.out.println("this task  can't started");

    }

    public void updateItem(Item item) {
        boolean existedI = false;
        try {
            for (Item it : items) {
                if (it.getName().equalsIgnoreCase(item.getName())) {
                    existedI = true;
                    it.setQuantityAv(item.getQuantityAv());
                    it.setMinimum(item.getMinimum());
                    it.setPrice(item.getPrice());
                    System.out.println("the item has been updated");
                }
            }
        } catch (NullPointerException e) {
            ExceptionLogger.logException(e);
            System.out.println(e.getMessage());
        }
        if (!existedI) {
            System.out.println("this item doesn't exist, you have to add it first");
        }
    }

    public boolean statusPlActive(String namepl) {
        try {
            boolean existed = false;
            for (ProductLine productline : productLines) {
                if (productline.getNameOfLine().equalsIgnoreCase(namepl)) {
                    existed = true;
                    productline.setActive(true);
                    productline.setStopped(false);
                    productline.setMaintenance(false);
                    System.out.println("the product line " + productline.getNameOfLine() + " has become in active situation");
                }
            }
            return existed;
        } catch (NullPointerException e) {
            ExceptionLogger.logException(e);
            System.out.println(e.getMessage());
        }
        return false;

    }

    public boolean statusPlMaintenance(String namepl) {
        boolean existed = false;
        try {
            for (ProductLine productline : productLines) {
                if (productline.getNameOfLine().equalsIgnoreCase(namepl)) {
                    existed = true;
                    productline.setActive(false);
                    productline.setStopped(false);
                    productline.setMaintenance(true);
                    System.out.println("the product line " + productline.getNameOfLine() + " has become in maintenance situation");
                }
            }
            return existed;
        } catch (NullPointerException e) {
            ExceptionLogger.logException(e);
            System.out.println(e.getMessage());
        }
        return false;
    }

    public boolean statusPlStopped(String namepl) {
        boolean existed = false;
        try {
            for (ProductLine productline : productLines) {
                if (productline.getNameOfLine().equalsIgnoreCase(namepl)) {
                    existed = true;
                    productline.setActive(false);
                    productline.setStopped(true);
                    productline.setMaintenance(false);
                    System.out.println("the product line " + productline.getNameOfLine() + " has become in stopped situation");
                }
            }
            return existed;
        } catch (NullPointerException e) {
            ExceptionLogger.logException(e);
            System.out.println(e.getMessage());
        }
        return false;

    }

    public void addItem(Item it) {
        boolean existedI = false;
        try {
            for (Item item : items) {
                if (item.getName().equals(it.getName())) {
                    existedI = true;
                    item.setQuantityAv(item.getQuantityAv() + it.getQuantityAv());
                    System.out.println("the item " + item.getName() + " already existed !" + '\n' + "and the  available quantity of it has become : " + item.getQuantityAv());
                    return;
                }
            }
        } catch (NullPointerException e) {
            ExceptionLogger.logException(e);
            System.out.println(e.getMessage());
        }
        if (!existedI) {
            items.add(it);
            System.out.println("the item " + it.getName() + " has been added !" + '\n' + "and the  available quantity of it has become : " + it.getQuantityAv());
        }
    }

    public void addProductLine(ProductLine line) {
        boolean existedPL = false;
        try {
            for (ProductLine pL : productLines) {
                if (pL.getNameOfLine().equalsIgnoreCase(line.getNameOfLine())) {
                    existedPL = true;
                    // هي الجملة أنتِ بتضيفيها عالواجهة بس لفهمك شو قصدي كتبتها :
                    System.out.println("this product line has already existed");
                    return;
                }
            }
        } catch (NullPointerException e) {
            ExceptionLogger.logException(e);
            System.out.println(e.getMessage());
        }
        if (!existedPL) {
            productLines.add(line);
            System.out.println("product line " + line.getNameOfLine() + " has been added ! ");
        }
    }

    public void addProduct(Product product, int amount) {
        boolean exist = false;
        int temp;
        try {
            for (Product prod : products) {
                if (prod.getName().equalsIgnoreCase(product.getName())) {
                    exist = true;
                    temp = prod.getAmountOfProduct() + amount;
                    prod.setAmountOfProduct(temp);
                    System.out.println("Product " + prod.getName() + " quantity available has become " + temp);
                }
            }
        } catch (NullPointerException e) {
            ExceptionLogger.logException(e);
            System.out.println(e.getMessage());
        }
        if (!exist) {
            product.setAmountOfProduct(amount);
            this.products.add(product);
            System.out.println(products);
        }
    }

    public void deleteItem(String nameOfItem) {
        boolean existedI = false;
        try {
            for (Item item : items) {
                if (item.getName().equalsIgnoreCase(nameOfItem)) {
                    existedI = true;
                    items.remove(item);
                    System.out.println("the item " + item.getName() + " has been removed");
                    return;
                }
            }
        } catch (NullPointerException ex) {
            System.out.println(ex.getMessage());
            ExceptionLogger.logException(ex);
        }
        if (!existedI)
            System.out.println("the item " + nameOfItem + " doesn't exist");
    }

    public boolean addTasks(Task task) {
        boolean existed = false;
        ProductLine productL = null;
        for (ProductLine productline : productLines) {
            if (productline.getNameOfLine().equalsIgnoreCase(task.getProductLine().getNameOfLine())) {
                existed = true;
                productL = productline;
                break;
            }
        }
        if (existed) {
            if (productL.isStopped()) {
                productL.setActive(true);
                productL.setMaintenance(false);
                productL.setStopped(false);
            }
            if (productL.isMaintenance()) {
                System.out.println("you can't added any task ");
                return false;
            }
            if (!productL.checkTask(task) && productL.isActive()) {
                productL.addtasks(task);
                productL.start();
                System.out.println("this task was added ! ");
                return true;
            } else if (productL.checkTask(task)) {
                System.out.println("this task is already existed");
                return false;
            }
        }
        if (!existed) {
            System.out.println("this product line doesn't exist");
        }
        return false;
    }

    public boolean cancelledTask(int idT) {
        try {
            for (ProductLine productline : productLines) {
                if (productline.checkTask(idT)) {
                    System.out.println("this task has been cancelled ");
                    return true;
                }
            }
            System.out.println("We cannot cancel this task");
            return false;
        } catch (NullPointerException e) {
            ExceptionLogger.logException(e);
            System.out.println(e.getMessage());
        }
        return false;
    }

    public void mostRequestedProduct(LocalDate date1, LocalDate date2) {
        ArrayList<Product> mostRequestedProducts = new ArrayList<>();
        boolean existedT = false;
        try {
            for (ProductLine productLine : productLines) {
                for (Task task : productLine.getTasks()) {
                    if (task.getFinalDate().isAfter(date1) && task.getFinalDate().isBefore(date2)) {
                        existedT = true;
                        mostRequestedProducts.add(task.getProduct());
                        break;
                    }
                }
                int max = 0;
                for (Product mostRequestedProduct : mostRequestedProducts) {
                    System.out.println(mostRequestedProduct);
                    if (max < mostRequestedProduct.getAmountOfProduct()) {
                        max = mostRequestedProduct.getAmountOfProduct();
                    }
                }
                for (Product p : products) {
                    if (p.getAmountOfProduct() == max) {
                        System.out.println(p);
                    }
                }
            }
            if (!existedT) {
                System.out.println("there is no products had been produced between these dates");
            }
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
            ExceptionLogger.logException(e);
        }
    }

    public void showTasksForProduct(String nameProduct) {
        boolean existed = false;
        try {
            for (ProductLine line : productLines) {
                for (Task task : line.getTasks()) {
                    if (task.getProduct().getName().equalsIgnoreCase(nameProduct)) {
                        existed = true;
                        System.out.println(task);
                    } else {
                        System.out.println("the product " + nameProduct + " does not exist");
                    }
                }
            }
            if (!existed)
                System.out.println("There are no tasks for " + nameProduct);
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
            ExceptionLogger.logException(e);
        }

    }

    public void showTasksForProductLine(String nameLine) {
        boolean existed = false;
        try {
            for (ProductLine productLine : productLines) {
                if (productLine.getNameOfLine().equalsIgnoreCase(nameLine)) {
                    existed = true;
                    if (productLine.getTasks().isEmpty()) {
                        System.out.println("there is no tasks for the product line " + nameLine);
                    } else {
                        for (Task task : productLine.getTasks())
                            System.out.println(task);
                        break;
                    }
                }
            }
            if (!existed)
                System.out.println("the product line " + nameLine + " does not exist !");
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
            ExceptionLogger.logException(e);
        }
    }

    public void showProductsForAllPl() {
        try {
            for (ProductLine pl : productLines) {
                for (Task task : pl.getTasks()) {
                    System.out.println(task.getProduct());
                }
            }
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
            ExceptionLogger.logException(e);
        }
    }

    public void showProductLinesOfProduct(String nameProduct, int idT) {
        boolean existed = false;
        for (ProductLine productLine : productLines) {
            for (Task task : productLine.getTasks()) {
                if (task.getProduct().getName().equalsIgnoreCase(nameProduct) && task.gettask_ID() == idT) {
                    existed = true;
                    System.out.println("the product line of the product " + task.getProduct().getName() + " is : " + productLine);
                }
            }
        }
        if (!existed)
            System.out.println("There is no production line that has this task with the ID :  " + idT + " and the product " + nameProduct);
    }

    public void showProductForPL(String nameLine) {
        int i = 0;
        boolean exist = false;
        try {
            for (ProductLine line : productLines) {
                if (line.getNameOfLine().equalsIgnoreCase(nameLine)) {
                    exist = true;
                    if (line.getTasks().isEmpty()) {
                        System.out.println("there is no products for the product line " + nameLine);
                    } else {
                        for (Task task : line.getTasks()) {
                            System.out.print("product " + (i + 1) + ":");
                            System.out.println(task.getProduct());
                            i++;
                        }
                        break;
                    }
                }
            }
            if (!exist) {
                System.out.println("this product line doesn't exist");
            }
        } catch (NullPointerException e) {
            e.getMessage();
            ExceptionLogger.logException(e);
        }
    }

    public Item findItemForProduct(String nameI) {
        for (Item item : items) {
            if (item.getName().equalsIgnoreCase(nameI)) {
                return item;
            }
        }
        return null;
    }

}
