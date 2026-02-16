/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package matrizrmi;

/**
 *
 * @author Usuario
 */
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class NotifierImpl extends UnicastRemoteObject implements INotifier {

    public NotifierImpl() throws RemoteException {
        super();
    }

    @Override
    public void notifyEvent(String msg) throws RemoteException {
        System.out.println("[Servidor -> Cliente] " + msg);
    }
}
