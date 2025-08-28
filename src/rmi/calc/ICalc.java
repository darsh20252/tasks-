package rmi.calc;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface ICalc extends Remote {
    int sum(int x, int y) throws RemoteException;
    int diff(int x, int y) throws RemoteException;
}
