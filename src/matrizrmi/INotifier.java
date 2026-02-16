/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package matrizrmi;

/**
 *
 * @author Usuario
 */
import java.rmi.Remote;
import java.rmi.RemoteException;

public interface INotifier extends Remote {
    void notifyEvent(String msg) throws RemoteException;
}
