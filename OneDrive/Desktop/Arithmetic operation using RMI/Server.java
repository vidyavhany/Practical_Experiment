import java.rmi.*;
import java.rmi.registry.*;
import java.rmi.server.*;

public class Server {

    // Implementation class
    public static class CalculatorImpl extends UnicastRemoteObject
            implements Calculator {

        protected CalculatorImpl() throws RemoteException {
            super();
        }

        public double add(double a, double b) {
            return a + b;
        }

        public double sub(double a, double b) {
            return a - b;
        }

        public double mul(double a, double b) {
            return a * b;
        }

        public double div(double a, double b) {
            if (b == 0) {
                System.out.println("Division by zero attempted!");
                return 0;
            }
            return a / b;
        }
    }

    // Server main
    public static void main(String[] args) {
        try {
            // Get server IP automatically
            String serverIP = java.net.InetAddress
                    .getLocalHost()
                    .getHostAddress();

            // Set RMI hostname
            System.setProperty("java.rmi.server.hostname", serverIP);

            // Create remote object
            CalculatorImpl obj = new CalculatorImpl();

            // Start RMI registry
            Registry registry = LocateRegistry.createRegistry(1099);

            // Bind service
            registry.rebind("CalcService", obj);

            System.out.println(
                "Calculator RMI Server started at " +
                serverIP + ":1099"
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}