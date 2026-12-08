package SingleTon.src;
import java.util.*;
public class Client {
    public static void main(String[] args) {
    DbconnectionPool pool1 = DbconnectionPool.getInstance("xyz",123,"Bhuvan");
        DbconnectionPool pool2 = DbconnectionPool.getInstance("abc",123,"BhuvanRaj");
    System.out.println("DEBUG");
    }
}
