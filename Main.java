import java.time.LocalDate;

public class Main {
    public static void main(String[] args) throws Exception {
        Factory f = new Factory();
        Password Password = new Password();
        LoginFrame login = new LoginFrame(Password.getLoginInfo(), f);
    }
}
