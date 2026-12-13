package tutorial.pkg8;

class Connection {
    private static int connectionCount = 0;
    private boolean isConnected;

    public Connection() {
        connectionCount++;
        isConnected = true;
    }

    public void disconnect() {
        if (isConnected && connectionCount > 0) {
            connectionCount--;
            isConnected = false;
        }
    }

    public static void displayConnectionCount() {
        System.out.println("Current connection count: " + connectionCount);
    }
}
public class T8Q5 {
    public static void main(String[] args) {
        Connection conn1 = new Connection();
        Connection.displayConnectionCount(); // Output: Current connection count: 1

        Connection conn2 = new Connection();
        Connection.displayConnectionCount(); // Output: Current connection count: 2

        Connection conn3 = new Connection();
        Connection.displayConnectionCount(); // Output: Current connection count: 3

        conn1.disconnect();
        Connection.displayConnectionCount(); // Output: Current connection count: 2

        conn2.disconnect();
        Connection.displayConnectionCount(); // Output: Current connection count: 1

        conn3.disconnect();
        Connection.displayConnectionCount(); // Output: Current connection count: 0
    }

}
