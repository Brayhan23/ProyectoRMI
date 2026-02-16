/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package matrizrmi;

/**
 *
 * @author Usuario
 */
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class Client {

    private static INotifier notifier;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            String host = "localhost";
            int port = 1099;

            Registry registry = LocateRegistry.getRegistry(host, port);
            IMagicSquare service = (IMagicSquare) registry.lookup("MagicSquareService");

            notifier = new NotifierImpl();
            service.registerCallback(notifier);

            System.out.print("Digite n (tamaño de la matriz NxN): ");
            int n = sc.nextInt();

            int[][] matrix = new int[n][n];

            System.out.println("Digite los " + (n * n) + " valores en orden (fila por fila):");
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    System.out.print("Valor [" + i + "][" + j + "]: ");
                    matrix[i][j] = sc.nextInt();
                }
            }

            service.setMatrix(matrix);

            System.out.println("\nMatriz recibida/mostrada por el servidor:");
            System.out.println(service.getMatrixAsString());

            boolean magic = service.isMagicSquare();
            System.out.println("¿Es cuadrado mágico?: " + (magic ? "SI" : "NO"));

            int magicSum = service.getMagicSum();
            if (magicSum != -1) {
                System.out.println("Suma mágica (filas/columnas/diagonal principal): " + magicSum);
            } else {
                System.out.println("Suma mágica: No aplica (no es mágico).");
            }

            long total = service.getTotalSumAllPositions();
            System.out.println("Suma total recorriendo todas las posiciones: " + total);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            sc.close();
        }
    }
}
