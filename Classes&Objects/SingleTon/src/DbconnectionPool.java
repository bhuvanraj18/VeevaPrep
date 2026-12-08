package SingleTon.src;
import java.util.*;
public class DbconnectionPool {
    private String url;
    private int maxPoolSize;
    private String password;
    private List<String> connections;
    private static DbconnectionPool instance;
    private DbconnectionPool(String url, int maxPoolSize, String password) {
        this.url = url;
        this.maxPoolSize = maxPoolSize;
        this.password = password;
        this.connections = new ArrayList<>(maxPoolSize);
    }

    public static DbconnectionPool getInstance(String url, int maxPoolSize, String password) {
        if(instance == null){
            synchronized (DbconnectionPool.class){
            if(instance == null){
            instance = new DbconnectionPool(url,maxPoolSize,password);
            }
            }
        }
        return instance;
    }
}
