import java.time.LocalDate;
import java.util.HashMap;

public class Task {
    private int task_ID;
    private static int idT = 1;
    private int inNeedQuant;
    private String customer;
    private LocalDate startDate;
    private LocalDate finalDate;
    private boolean running, cancelled, completed, waiting;
    private Product product;
    private ProductLine productLine;
    Factory factory = new Factory();
    private HashMap<Item, Integer> reservedItem = new HashMap<>();

    public Task(int inNeedQuant, String customer, LocalDate finalDate, String nameP,String nameOfPl , String nameOfItem , int quantityOfItem ) {
        this.task_ID = idT++;
        try {
            if (inNeedQuant < 0) throw new IllegalArgumentException();
            this.inNeedQuant = inNeedQuant;
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            ExceptionLogger.logException(e);
        }
        this.customer = customer;
        this.startDate = LocalDate.now();
        try {
            if (finalDate.isBefore(startDate))
                throw new InvalidDateException("This Date is in the past");
        } catch (InvalidDateException ex) {
            System.out.println(ex);
            ExceptionLogger.logException(ex);
        }
        this.finalDate = finalDate;
        this.product = new Product(nameP , factory.findItemForProduct(nameOfItem) , quantityOfItem);
        this.productLine = new ProductLine(nameOfPl);
        this.cancelled = false;
        this.completed = false;
        this.running = false;
        this.waiting = false;
    }

    public int gettask_ID() {
        return task_ID;
    }

    public int getinNeedQuant() {
        return inNeedQuant;
    }

    public String getCustomer() {
        return customer;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getFinalDate() {
        return finalDate;
    }

    public void setRunning(boolean running) {
        this.running = running;
    }

    public boolean isRunning() {
        return running;
    }

    public boolean isWaiting() {
        return waiting;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCancelled(boolean cancelled) {
        this.cancelled = cancelled;
    }

    public boolean isCancelled() {
        return cancelled;
    }

    public Product getProduct() {
        return product;
    }

    public ProductLine getProductLine() {
        return productLine;
    }

    public HashMap<Item, Integer> getReservedItem() {
        return reservedItem;
    }

    public String getStatus() {
        if (running)
            return "Running";
        if (completed)
            return "completed";
        if (cancelled)
            return "cancelled";
        if (waiting)
            return "waiting";
        return null;
    }

    @Override
    public String toString() {
        return "{" +
                "number_ID=" + task_ID +
                ", inNeedQuant=" + inNeedQuant +
                ", customer='" + customer + '\'' +
                ", startDate=" + startDate +
                ", finalDate=" + finalDate +
                ", product=" + product +
                ", productLine=" + productLine +
                '}' + "\n";
    }

    public void executed() {
        System.out.println("the task with the id " + this.task_ID + "is executed ");
        factory.startTask(this);
    }
}
