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

public class MagicSquareImpl extends UnicastRemoteObject implements IMagicSquare {

    private int[][] matrix;
    private INotifier clientCallback; // referencia remota del cliente (callback)

    public MagicSquareImpl() throws RemoteException {
        super();
    }

    // Método auxiliar para no repetir código de callback
    private void notifyClient(String msg) {
        try {
            if (clientCallback != null) {
                clientCallback.notifyEvent(msg);
            }
        } catch (Exception e) {
            // Si el cliente se cerró o falló la red, evitamos tumbar el servidor
            clientCallback = null;
        }
    }

    @Override
    public synchronized void registerCallback(INotifier client) throws RemoteException {
        this.clientCallback = client;
        notifyClient("Callback registrado correctamente en el servidor.");
    }

    @Override
    public synchronized void setMatrix(int[][] matrix) throws RemoteException {
        if (matrix == null || matrix.length == 0 || matrix.length != matrix[0].length) {
            throw new RemoteException("La matriz debe ser cuadrada y no nula.");
        }
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            if (matrix[i] == null || matrix[i].length != n) {
                throw new RemoteException("La matriz debe ser estrictamente NxN.");
            }
        }

        this.matrix = matrix;
        notifyClient("Matriz recibida en el servidor. Tamaño: " + n + "x" + n);

        // Notificación extra: suma total al recorrer posiciones
        notifyClient("Suma total (recorriendo todas las posiciones): " + getTotalSumAllPositions());

        // Notificación extra: resultado de validación
        boolean magic = isMagicSquare();
        notifyClient("Validación ejecutada. ¿Es cuadrado mágico?: " + (magic ? "SI" : "NO"));
        if (magic) {
            notifyClient("Suma mágica: " + getMagicSum());
        }
    }

    @Override
    public synchronized String getMatrixAsString() throws RemoteException {
        if (matrix == null) {
            return "Matriz no asignada.\n";
        }

        StringBuilder sb = new StringBuilder();
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                sb.append(String.format("%4d", matrix[i][j]));
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    @Override
    public synchronized boolean isMagicSquare() throws RemoteException {
        if (matrix == null) {
            return false;
        }
        int n = matrix.length;

        int target = 0;
        for (int j = 0; j < n; j++) {
            target += matrix[0][j];
        }

        // Suma de filas
        for (int i = 1; i < n; i++) {
            int sum = 0;
            for (int j = 0; j < n; j++) {
                sum += matrix[i][j];
            }
            if (sum != target) {
                return false;
            }
        }

        // Suma de columnas
        for (int j = 0; j < n; j++) {
            int sum = 0;
            for (int i = 0; i < n; i++) {
                sum += matrix[i][j];
            }
            if (sum != target) {
                return false;
            }
        }

        // Diagonal principal
        int diag = 0;
        for (int i = 0; i < n; i++) {
            diag += matrix[i][i];
        }
        if (diag != target) {
            return false;
        }

        return true;
    }

    @Override
    public synchronized int getMagicSum() throws RemoteException {
        if (matrix == null) {
            return -1;
        }
        if (!isMagicSquare()) {
            return -1;
        }

        int n = matrix.length;
        int sum = 0;
        for (int j = 0; j < n; j++) {
            sum += matrix[0][j];
        }
        return sum;
    }

    @Override
    public synchronized long getTotalSumAllPositions() throws RemoteException {
        if (matrix == null) {
            return 0;
        }

        int n = matrix.length;
        long total = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                total += matrix[i][j];
            }
        }
        return total;
    }
}
