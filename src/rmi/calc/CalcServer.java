package rmi.calc;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class CalcServer {
    public static void main(String[] args) {
        try {
            int port = 6000;
            Registry reg = LocateRegistry.createRegistry(port);

            ICalc service = new CalcService();
            reg.rebind("MyCalc", service);

            System.out.println("✅ Server ready on port " + port);
            System.out.println("✅ Service registered as 'MyCalc'");
        } catch (Exception e) {
            System.err.println("❌ Server error: " + e);
            e.printStackTrace();
        }
    }
}
