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

        String deviceId = "DEVICE-001";

        try (Connection connection = DriverManager.getConnection(
                DB_URL, DB_USER, DB_PASSWORD)) {

            System.out.println("conexion a oracle establecida .");

            for (int i = 1; i <= 10; i++) {

                double temperature = generateTemperature();
                double voltage = generateVoltage();
                double speed  = generateSpeed();
                String status = generateStatus(temperature, voltage);

                // mostrar en consola
                System.out.println("---------------------------------");
                System.out.println("Lectura #" + i);
                System.out.println("Dispositivo : " + deviceId);
                System.out.println("Temperatura : " + temperature + " °C");
                System.out.println("Voltaje     : " + voltage + " V");
                System.out.println("Velocidad   : " + speed + " km/h");
                System.out.println("Estado      : " + status);

                // Registrar en BD
                insertTelemetry(
                        connection,
                        deviceId,
                        temperature,
                        voltage,
                        speed,
                        status
                );

                Thread.sleep(1000); // Simulación tiempo real
            }

            System.out.println("=================================");
            System.out.println(" Telemetría finalizada correctamente ");
            System.out.println("=================================");

        } catch (Exception e) {
            System.err.println("Error en el sistema de telemetría");
            e.printStackTrace();
        }
    }

    private static void insertTelemetry(
            Connection connection,
            String deviceId,
            double temperature,
            double voltage,
            double speed,
            String status
    ) throws SQLException {

        String sql = "{ call INSERT_TELEMETRY(?,?,?,?,?) }";

        try (CallableStatement cs = connection.prepareCall(sql)) {
            cs.setString(1, deviceId);
            cs.setDouble(2, temperature);
            cs.setDouble(3, voltage);
            cs.setDouble(4, speed);
            cs.setString(5, status);
            cs.execute();
        }
    }

// ===== Simulación de sensores =====

    private static double generateTemperature() {
        return Math.round((20 + random.nextDouble() * 40) * 100.0) / 100.0;
    }

    private static double generateVoltage() {
        return Math.round((11 + random.nextDouble() * 2) * 100.0) / 100.0;
    }

    private static double generateSpeed() {
        return Math.round((random.nextDouble() * 120) * 100.0) / 100.0;
    }

    private static String generateStatus(double temperature, double voltage) {
        if (temperature > 55 || voltage < 11.5) {
            return "ALERTA";
        }
        return "NORMAL";
    }
}