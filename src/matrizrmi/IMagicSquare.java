/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package matrizrmi;


import java.rmi.Remote;
import java.rmi.RemoteException;

public interface IMagicSquare extends Remote {
    void setMatrix(int[][] matrix) throws RemoteException;

    String getMatrixAsString() throws RemoteException;

    boolean isMagicSquare() throws RemoteException;

    int getMagicSum() throws RemoteException; // suma por fila/col/diagonal principal si es mágico; si no, puede devolver -1

    long getTotalSumAllPositions() throws RemoteException; // suma total al recorrer todas las posiciones
    
    void registerCallback(INotifier client) throws RemoteException;

}