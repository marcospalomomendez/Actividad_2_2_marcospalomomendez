import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PruebaPool {

    public static void main(String[] args) {

        String sql = "SELECT nombre FROM empleados";

        for (int i = 1; i <= 3; i++) {
            try {
                Connection conn = ConexionPool.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();
                System.out.println("Conexión #" + i);
                while (rs.next()) {
                    System.out.println("Empleado: " + rs.getString("nombre"));
                }
                System.out.println("------------------------------");

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        ConexionPool.cerrarPool();
    }
}
