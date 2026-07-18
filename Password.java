import java.util.HashMap;

public class Password {
    HashMap<String, String> logininfo = new HashMap<String, String>();

    Password() {
        logininfo.put("zaid", "123");
        logininfo.put("sidra", "456");
        logininfo.put("coco", "789");
    }

    public HashMap getLoginInfo() {
        return logininfo;
    }
}