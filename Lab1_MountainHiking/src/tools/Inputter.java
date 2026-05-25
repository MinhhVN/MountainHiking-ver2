/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tools;
import java.util.Scanner;

// Lớp này đóng vai trò "Bảo vệ cổng". Controller sẽ sai thằng này đi hỏi người dùng.
public class Inputter {
    // Khởi tạo máy quét nhập phím
    private Scanner sc = new Scanner(System.in);

    // Hàm ép nhập chuỗi đúng Regex
    public String getString(String msg, String regex) {
        while (true) { // Vòng lặp vô tận, nhập sai bắt nhập lại
            System.out.print(msg); // In ra câu thông báo (vd: "Enter ID: ")
            String input = sc.nextLine().trim(); // Lấy chữ người dùng gõ, cắt khoảng trắng 2 đầu
            
            if (input.isEmpty()) { // Trống thì chửi
                System.out.println("Input cannot be empty!");
                continue; // Bắt nhập lại
            }
            // Nếu có truyền Regex vào VÀ dữ liệu gõ không khớp Regex -> chửi
            if (regex != null && !input.matches(regex)) {
                System.out.println("Invalid format. Please try again!");
                continue; // Bắt nhập lại
            }
            return input; // Dữ liệu ngon lành thì trả về cho Controller
        }
    }

    // Hàm ép nhập số thực (tiền) phải > 0
    public double getDouble(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                double value = Double.parseDouble(sc.nextLine().trim()); // Ép kiểu chữ thành số
                if (value > 0) return value; // Tiền > 0 thì cho qua
                System.out.println("Value must be > 0!");
            } catch (NumberFormatException e) {
                // Nếu người dùng gõ chữ "abc" thay vì số -> Bắt lỗi tránh sập app
                System.out.println("Invalid number format!");
            }
        }
    }
}
