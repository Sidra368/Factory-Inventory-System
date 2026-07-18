import org.w3c.dom.ls.LSOutput;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

public class InventoryReading {
    private String fileName;
    ArrayList <Item> items = new ArrayList<>();

    public InventoryReading(String fileName) {
        this.fileName = fileName;
    }

    public void readingTheFileStatus(Factory factory) {
        try {
            BufferedReader read = new BufferedReader(new FileReader(fileName));
            String line = read.readLine();
            if (line == null) {
                System.out.println("The file is empty");
                return;
            }
            while ((line = read.readLine()) != null) {
                if (line.isBlank())
                    continue;
                String[] part = line.split(",");
                int ID = Integer.parseInt(part[0].trim());
                String name = part[1].trim();
                String category = part[2].trim();
                float price = Float.parseFloat(part[3].trim());
                int quant = Integer.parseInt(part[4].trim());
                int minimum = Integer.parseInt(part[5].trim());

                Item item = new Item(name, category, price, quant, minimum);
                item.setitem_ID(ID);
                items.add(item);
            }
            System.out.println(items);
            factory.setItems(items);
        }
        catch (FileNotFoundException ex) {
            Logger.getLogger(InventoryReading.class.getName()).log(Level.SEVERE, null, ex);
            ExceptionLogger.logException(ex);
        }
        catch (IOException ex) {
            Logger.getLogger(InventoryReading.class.getName()).log(Level.SEVERE, null, ex);
            ExceptionLogger.logException(ex);
        }
        catch (StringIndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
            ExceptionLogger.logException(e);
        }
        catch (NumberFormatException e) {
            System.out.println(e.getMessage());
            ExceptionLogger.logException(e);
        }
    }
}
