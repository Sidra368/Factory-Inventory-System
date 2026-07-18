import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class InventoryWriting {
    private String fileName;

    public InventoryWriting(String fileName) {
        this.fileName = fileName;
    }

    public void saveFileItems(Factory factory) {
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(fileName));
            bufferedWriter.write("ID , name , category , price , quantity , minimum");
            for (Item item : factory.getItems()) {
                bufferedWriter.newLine();
                bufferedWriter.write(item.getitem_ID() + " , " + item.getName() + " , " + item.getCategory() + " , " + item.getPrice() + " , " + item.getQuantityAv() + " , " + item.getMinimum());
            }
            bufferedWriter.flush();
            bufferedWriter.close();
        } catch (IOException ex) {
            Logger.getLogger(InventoryWriting.class.getName()).log(Level.SEVERE, null, ex);
            ExceptionLogger.logException(ex);
        }
    }

    public void saveFileProducts(Factory factory) {
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(fileName));
            bufferedWriter.write("ID , name , amount , items used");
            for (Product product : factory.getProducts()) {
                String[] items = new String[product.getMap().size()];
                int i = 0;
                for (Item item : product.getMap().keySet()) {
                    items[i] = item.getName();
                    i++;
                }
                String allItems = String.join(" - ", items);
                bufferedWriter.newLine();
                bufferedWriter.write(product.getProduct_ID() + " , " + product.getName() + " , " + product.getAmountOfProduct() + " , " + allItems);
            }
            bufferedWriter.flush();
            bufferedWriter.close();
        } catch (IOException ex) {
            Logger.getLogger(ex.getMessage());
            ExceptionLogger.logException(ex);
        }
    }

    public void saveFileProductLines(Factory factory) {
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(fileName));
            bufferedWriter.write("ID , name , status , tasks");
            for (ProductLine productLine : factory.getProductLines()) {
                bufferedWriter.newLine();
                bufferedWriter.write(productLine.getproductL_ID() + " , " + productLine.getNameOfLine() + " , " + productLine.statusOfProductLine() + " , " + productLine.getTasks().size());
            }
            bufferedWriter.flush();
            bufferedWriter.close();
        } catch (IOException ex) {
            Logger.getLogger(ex.getMessage());
            ExceptionLogger.logException(ex);
        }
    }

    public void saveFileTasks(Factory factory) {
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(fileName));
            bufferedWriter.write("ID , product line , product , quantity of products , costumer , status , start date , final date");
            for (ProductLine productLine : factory.getProductLines()) {
                for (Task task : productLine.getTasks()) {
                    bufferedWriter.newLine();
                    bufferedWriter.write(task.gettask_ID() + " , " + task.getProductLine().getNameOfLine() + " , " + task.getProduct().getName() + " , " + task.getinNeedQuant() + " , " + task.getCustomer() + " , " + task.getStatus() + " , " + task.getStartDate() + " , " + task.getFinalDate());
                }
            }
            bufferedWriter.flush();
            bufferedWriter.close();
        } catch (IOException ex) {
            Logger.getLogger(ex.getMessage());
            ExceptionLogger.logException(ex);
        }
    }
}
