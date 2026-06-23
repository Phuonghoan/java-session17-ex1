import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static MovieManagement movieManagement = new MovieManagement();

    public static void main(String[] args) {
        int choice;

        while (true) {
            System.out.println("========== MENU QUẢN LÝ PHIM ==========");
            System.out.println("1. Thêm phim");
            System.out.println("2. Liệt kê phim");
            System.out.println("3. Sửa phim");
            System.out.println("4. Xóa phim");
            System.out.println("0. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            try {
                choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        addMovie();
                        break;

                    case 2:
                        movieManagement.listMovies();
                        break;

                    case 3:
                        updateMovie();
                        break;

                    case 4:
                        deleteMovie();
                        break;

                    case 0:
                        System.out.println("Kết thúc chương trình.");
                        System.exit(0);
                        break;

                    default:
                        System.out.println("Lựa chọn không hợp lệ.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Lỗi: Vui lòng nhập số.");
                scanner.nextLine();
            }

            System.out.println();
        }
    }

    public static void addMovie() {
        String title = inputRequiredString("Nhập tiêu đề phim: ");
        String director = inputRequiredString("Nhập đạo diễn: ");
        int year = inputInt("Nhập năm phát hành: ");

        movieManagement.addMovie(title, director, year);
    }

    public static void updateMovie() {
        int id = inputInt("Nhập ID phim cần sửa: ");
        String title = inputRequiredString("Nhập tiêu đề phim mới: ");
        String director = inputRequiredString("Nhập đạo diễn mới: ");
        int year = inputInt("Nhập năm phát hành mới: ");

        movieManagement.updateMovie(id, title, director, year);
    }

    public static void deleteMovie() {
        int id = inputInt("Nhập ID phim cần xóa: ");
        movieManagement.deleteMovie(id);
    }

    public static String inputRequiredString(String message) {
        String value;

        while (true) {
            System.out.print(message);
            value = scanner.nextLine();

            if (!value.trim().isEmpty()) {
                return value;
            }

            System.out.println("Lỗi: Không được để trống.");
        }
    }

    public static int inputInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                int number = scanner.nextInt();
                scanner.nextLine();
                return number;

            } catch (InputMismatchException e) {
                System.out.println("Lỗi: Vui lòng nhập số nguyên.");
                scanner.nextLine();
            }
        }
    }
}