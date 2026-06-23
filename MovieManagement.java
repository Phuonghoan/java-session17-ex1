import java.sql.*;

public class MovieManagement {
    private static final String URL = "jdbc:postgresql://localhost:5432/movie_db";
    private static final String USER = "postgres";
    private static final String PASSWORD = "Sin0602";

    public void addMovie(String title, String director, int year) {
        String sql = "CALL add_movie(?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             CallableStatement stmt = conn.prepareCall(sql)) {

            stmt.setString(1, title);
            stmt.setString(2, director);
            stmt.setInt(3, year);

            stmt.execute();
            System.out.println("Thêm phim thành công.");

        } catch (SQLException e) {
            System.out.println("Lỗi khi thêm phim: " + e.getMessage());
        }
    }

    public void listMovies() {
        String sql = "SELECT * FROM list_movies()";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            System.out.println("===== DANH SÁCH PHIM =====");

            boolean hasData = false;

            while (rs.next()) {
                hasData = true;

                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Tiêu đề: " + rs.getString("title"));
                System.out.println("Đạo diễn: " + rs.getString("director"));
                System.out.println("Năm phát hành: " + rs.getInt("year"));
                System.out.println("-------------------------");
            }

            if (!hasData) {
                System.out.println("Chưa có phim nào trong danh sách.");
            }

        } catch (SQLException e) {
            System.out.println("Lỗi khi liệt kê phim: " + e.getMessage());
        }
    }

    public void updateMovie(int id, String title, String director, int year) {
        String sql = "CALL update_movie(?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             CallableStatement stmt = conn.prepareCall(sql)) {

            stmt.setInt(1, id);
            stmt.setString(2, title);
            stmt.setString(3, director);
            stmt.setInt(4, year);

            stmt.execute();
            System.out.println("Cập nhật phim thành công.");

        } catch (SQLException e) {
            System.out.println("Lỗi khi cập nhật phim: " + e.getMessage());
        }
    }

    public void deleteMovie(int id) {
        String sql = "CALL delete_movie(?)";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             CallableStatement stmt = conn.prepareCall(sql)) {

            stmt.setInt(1, id);

            stmt.execute();
            System.out.println("Xóa phim thành công.");

        } catch (SQLException e) {
            System.out.println("Lỗi khi xóa phim: " + e.getMessage());
        }
    }
}