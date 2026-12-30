package Connection;
import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.*;
import java.util.Properties;

public class Connections {
    private static Connection conn;

    // Đọc cấu hình từ file .env ở thư mục gốc của project
    private static Properties loadEnv() {
        Properties env = new Properties();
        try (Reader reader = Files.newBufferedReader(Path.of(".env"))) {
            env.load(reader);
        } catch (IOException e) {
            System.out.println("Không đọc được file .env. Hãy copy .env.example thành .env.");
        }
        return env;
    }

    public static void getColection() {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        Properties env = loadEnv();
        String user = env.getProperty("DB_USER", "sa");
        String pass = env.getProperty("DB_PASSWORD", "");
        try {
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433; databaseName = QLDOANHTHU; encrypt = false; trustSeverCerLificate = true", user, pass);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
    //Hàm chạy câu lệnh select
    public static ResultSet ThucThiLenhSelect(String CauLenhSQL) {
        try{
            Statement stm = conn.createStatement();
            return stm.executeQuery(CauLenhSQL);
        } catch (SQLException ex) {
            System.out.println("Lỗi thực hiện lệnh truy vấn SQL");
            System.out.println("Câu lệnh của bạn: "+CauLenhSQL);
            System.out.println("Lỗi chi tiết : " + ex.getMessage());
        }
        return null; // truong hop loi
    }
    public static int ThucThi3Lenh (String CauLenhSQL) /*Thực thi 3 lệnh insert, update, delete*/{
        try{
            Statement stm = conn.createStatement();
            return stm.executeUpdate(CauLenhSQL);
        } catch (SQLException ex) {
            System.out.println("Lỗi thực hiện lệnh truy vấn SQL");
            System.out.println("Câu lệnh của bạn: "+CauLenhSQL);
            System.out.println("Lỗi chi tiết : " + ex.getMessage());
        }
        return 0;
    }

    public static void main(String args []) {
        getColection();
    }
}