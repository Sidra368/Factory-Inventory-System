import java.util.ArrayList;

public class ProductLine extends Thread {
    private int productL_ID;
    private static int idI = 1;
    private String nameOfLine;
    private ArrayList<Task> tasks = new ArrayList<>();
    private boolean active;
    private boolean stopped;
    private boolean maintenance;
    private int completedTask;
    private int currentTask;

    public ProductLine(String nameOfLine) {
        this.productL_ID = idI++;
        this.nameOfLine = nameOfLine;
        this.active = false;
        this.stopped = true;
        this.maintenance = false;
    }

    public void setTasks(ArrayList<Task> tasks) {
        this.tasks = tasks;
    }

    public ArrayList<Task> getTasks() {
        return tasks;
    }

    public int getproductL_ID() {
        return productL_ID;
    }

    public void setproductL_ID(int productL_ID) {
        this.productL_ID = productL_ID;
    }

    public String getNameOfLine() {
        return nameOfLine;
    }

    public void setNameOfLine(String nameOfLine) {
        this.nameOfLine = nameOfLine;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean isActive() {
        return active;
    }

    public void setStopped(boolean stopped) {
        this.stopped = stopped;
    }

    public boolean isStopped() {
        return stopped;
    }

    public void setMaintenance(boolean maintenance) {
        this.maintenance = maintenance;
    }

    public boolean isMaintenance() {
        return maintenance;
    }

    @Override
    public String toString() {
        return "{" +
                "productL_ID=" + productL_ID +
                ", nameOfLine='" + nameOfLine + '\'' +
                ", tasks=" + tasks +
                '}' + "\n";
    }

    public synchronized void addtasks(Task task) {
        this.tasks.add(task);
        notify();
    }

    public boolean checkTask(Task t) {
        try {
            for (Task task : tasks) {
                if ((task.getinNeedQuant() == t.getinNeedQuant()) && (task.getProduct().getName().equals(t.getProduct().getName())) && (task.getProductLine().getNameOfLine().equals(t.getProductLine().getNameOfLine())) && (task.getFinalDate().equals(t.getFinalDate())) && (task.getCustomer().equalsIgnoreCase(t.getCustomer()))) {
                    return true;
                }
            }
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
            ExceptionLogger.logException(e);
        }
        return false;
    }

    public boolean checkTask(int taskID) {
        try {
            for (Task task : tasks) {
                if (task.gettask_ID() == taskID) {
                    if (task.isCompleted())
                        return false;
                    else {
                        task.setCancelled(true);
                        tasks.remove(task);
                        return true;
                    }
                }
            }
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
            ExceptionLogger.logException(e);
        }
        return false;
    }

    public String statusOfProductLine() {
        if (isActive())
            return "Active";
        if (isMaintenance())
            return "Maintenance";
        if (isStopped())
            return "Stopped";
        return null;
    }

    public void run() {
        while (isActive()) {
            Task task = null;
            synchronized (this) {
                if (!tasks.isEmpty()) {
                    if (currentTask < tasks.size()) {
                        task = tasks.get(currentTask);
                        currentTask++;
                    } else {
                        stopped = true;
                        active = false;
                    }

                }
            }
            if (task != null) {
                task.executed();
                completedTask++;
                System.out.println(rate() + "%");
            }
        }
    }

    public double rate() {
        return (double) completedTask / tasks.size() * 100;
    }

    public Object[] getReportForTable() {
        double performance = rate();
        return new Object[]{
                nameOfLine,
                tasks.size(),
                String.format("%.2f%%", performance)
        };
    }

}