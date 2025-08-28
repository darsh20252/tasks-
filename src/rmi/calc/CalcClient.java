package rmi.calc;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class CalcClient {
    public static void main(String[] args) {
        try {
            String host = "127.0.0.1"; // change to server IP if remote
            int port = 6000;

            Registry reg = LocateRegistry.getRegistry(host, port);
            ICalc calc = (ICalc) reg.lookup("MyCalc");

            int a = 20, b = 7;
            System.out.println("👉 sum(" + a + "," + b + ") = " + calc.sum(a, b));
            System.out.println("👉 diff(" + a + "," + b + ") = " + calc.diff(a, b));

        } catch (Exception e) {
            System.err.println("❌ Client error: " + e);
            e.printStackTrace();
        }
    }
}
