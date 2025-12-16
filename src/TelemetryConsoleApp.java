import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Random;

public class TelemetryConsoleApp {

    // configuracion oracle .
    private static final String DB_URL =
            "jdbc:oracle:thin:@//localhost:1521/orcl";
    private static final String DB_USER = "system";
    private static final String DB_PASSWORD = "Tapiero123";

    private static final Random random = new Random();

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("   SISTEMA DE TELEMETRÍA - JAVA   ");
        System.out.println("=================================");     
    }
}