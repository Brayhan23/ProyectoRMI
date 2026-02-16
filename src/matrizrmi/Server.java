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

public class Server {
    public static void main(String[] args) {
        try {
            int port = 1099; // estándar
            Registry registry = LocateRegistry.createRegistry(port);

            IMagicSquare service = new MagicSquareImpl();
            registry.rebind("MagicSquareService", service);

            System.out.println("Servidor RMI listo en puerto " + port);
            System.out.println("Servicio: MagicSquareService");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
