//2.2.
import javax.swing.JOptionPane;

public class TinhToanHaiSo {
    public static void main(String[] args) {
        String strSo1, strSo2;
        
        strSo1 = JOptionPane.showInputDialog(null, 
                "Vui lòng nhập số thứ nhất: ", "Nhập liệu", 
                JOptionPane.INFORMATION_MESSAGE);
        
        strSo2 = JOptionPane.showInputDialog(null, 
                "Vui lòng nhập số thứ hai: ", "Nhập liệu", 
                JOptionPane.INFORMATION_MESSAGE);
        
        // Chuyển từ String sang double
        double so1 = Double.parseDouble(strSo1);
        double so2 = Double.parseDouble(strSo2);
        
        double tong = so1 + so2;
        double hieu = so1 - so2;
        double tich = so1 * so2;
        
        String ketQua = "Tổng: " + tong + "\n";
        ketQua += "Hiệu: " + hieu + "\n";
        ketQua += "Tích: " + tich + "\n";
        
        // Kiểm tra lỗi chia cho 0
        if (so2 != 0) {
            double thuong = so1 / so2;
            ketQua += "Thương: " + thuong;
        } else {
            ketQua += "Thương: Không thể chia cho 0";
        }
        
        JOptionPane.showMessageDialog(null, ketQua, "Kết quả", JOptionPane.INFORMATION_MESSAGE);
        System.exit(0);
    }
}