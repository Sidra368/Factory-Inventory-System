import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ExceptionLogger {
    private static final String nameFile="error.txt";
    public static void logException(Exception e){
        try {
            DateTimeFormatter formatter=DateTimeFormatter.ofPattern("yyyy-MM-dd  hh:mm:ss");
            BufferedWriter write=new BufferedWriter(new FileWriter(nameFile,true));
            write.write("name class : " + e.getClass().getName() + " , " +  e.getMessage() + " , " + " Time : " + LocalDateTime.now().format(formatter));
            write.newLine();
            write.close();
            write.flush();
        }
        catch (IOException ex) {
            Logger.getLogger(ExceptionLogger.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
