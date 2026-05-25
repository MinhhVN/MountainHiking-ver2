/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import fileio.FileObject;
import models.Student;

public class StudentList {
    private List<Student> list = new ArrayList<>(); // Has-A
    private String pathFile;
    private boolean saved = true; // theo dõi xem dữ liệu đã được lưu xuống file chưa

    public StudentList(String pathFile) {
        this.pathFile = pathFile;
        FileObject.readFromFile(this.list, this.pathFile);
    }

    public boolean isSaved() { return saved; }

    // Luồng: Hàm add trả về boolean. Thất bại (trùng ID) -> false. Thành công -> true.
    public boolean add(Student s) {
        if (searchById(s.getId()) != null) return false; // Chặn trùng ID
        list.add(s);
        this.saved = false; // Đánh dấu là mảng đã bị thay đổi, cần Save lại
        return true;
    }

    public Student searchById(String id) {
        for (Student s : list) {
            if (s.getId().equalsIgnoreCase(id)) return s;
        }
        return null;
    }

    public void displayList() {
        for (Student s : list) System.out.println(s);
    }

    public void saveToFile() {
        if (!saved) {
            // Gọi tầng fileio để ghi đè file
            if (FileObject.saveToFile(this.list, this.pathFile)) {
                this.saved = true; // Cập nhật cờ sau khi lưu thành công
            }
        }
    }

    // LUỒNG XỬ LÝ THỐNG KÊ (Không cần đẻ thêm class Statistic)
    // Tính toán trực tiếp số người và tổng tiền cho từng ngọn núi
    public Map<String, double[]> getStatistics() {
        // Map<Mã núi, Mảng(số người, tổng tiền)>
        Map<String, double[]> stats = new HashMap<>(); 
        for (Student s : list) {
            String mCode = s.getMountainCode();
            if (stats.containsKey(mCode)) {
                double[] data = stats.get(mCode);
                data[0]++; // Tăng số người
                data[1] += s.getTuitionFee(); // Cộng dồn tiền
            } else {
                stats.put(mCode, new double[]{1, s.getTuitionFee()}); // Tạo mới
            }
        }
        return stats;
    }
}