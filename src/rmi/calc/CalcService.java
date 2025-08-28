package rmi.calc;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class CalcService extends UnicastRemoteObject implements ICalc {

    protected CalcService() throws RemoteException {
        super();
    }

    @Override
    public int sum(int x, int y) throws RemoteException {
        System.out.println("[SERVER] Calculating sum of " + x + " + " + y);
        return x + y;
    }

    @Override
    public int diff(int x, int y) throws RemoteException {
        System.out.println("[SERVER] Calculating diff of " + x + " - " + y);
        return x - y;
    }
}
