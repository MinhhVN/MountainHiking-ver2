/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package tools;
/**
 *
 * @author tonyn
 */

// Chứa các bộ luật Regex. Bất kỳ sự thay đổi nào về định dạng ID, SĐT đều sửa ở đây.
public interface Acceptable {
    String STUDENT_ID_VALID = "^(SE|HE|DE|QE|CE)\\d{6}$"; // ID bắt đầu bằng ký tự + 6 số
    String NAME_VALID = "^[A-Za-z\\s]{2,50}$";            // Tên chỉ chứa chữ cái và dấu cách
    String EMAIL_VALID = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
    String PHONE_VALID = "^(03|05|07|08|09)\\d{8}$";      // SĐT Việt Nam 10 số
    
    // Dùng để logic Controller kiểm tra mạng nào được giảm giá
    String VIETTEL_VALID = "^(086|096|097|098|032|033|034|035|036|037|038|039)\\d{7}$";
    String VNPT_VALID = "^(088|091|094|083|084|085|081|082)\\d{7}$";
}