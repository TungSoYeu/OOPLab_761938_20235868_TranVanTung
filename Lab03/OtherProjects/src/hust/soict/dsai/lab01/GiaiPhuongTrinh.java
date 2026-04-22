package hust.soict.dsai.lab01;

import java.util.Scanner;

public class GiaiPhuongTrinh {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("1. Phương trình bậc nhất (ax + b = 0)");
        System.out.println("2. Hệ phương trình bậc nhất 2 ẩn (a11*x1 + a12*x2 = b1; a21*x1 + a22*x2 = b2)");
        System.out.println("3. Phương trình bậc hai (ax^2 + bx + c = 0)");
        System.out.print("Chọn một tùy chọn: ");
        int luaChon = scanner.nextInt();
        
        if (luaChon == 1) {
            System.out.print("Nhập a: ");
            double a = scanner.nextDouble();
            System.out.print("Nhập b: ");
            double b = scanner.nextDouble();
            
            if (a == 0) {
                if (b == 0) {
                    System.out.println("Phương trình có vô số nghiệm.");
                } else {
                    System.out.println("Phương trình vô nghiệm.");
                }
            } else {
                double x = -b / a;
                System.out.println("Nghiệm của phương trình là x = " + x);
            }
            
        } else if (luaChon == 2) {
            System.out.print("Nhập a11, a12, b1: ");
            double a11 = scanner.nextDouble();
            double a12 = scanner.nextDouble();
            double b1 = scanner.nextDouble();
            
            System.out.print("Nhập a21, a22, b2: ");
            double a21 = scanner.nextDouble();
            double a22 = scanner.nextDouble();
            double b2 = scanner.nextDouble();
            
            double d = a11 * a22 - a21 * a12;
            double d1 = b1 * a22 - b2 * a12;
            double d2 = a11 * b2 - a21 * b1;
            
            if (d != 0) {
                double x1 = d1 / d;
                double x2 = d2 / d;
                System.out.println("Hệ phương trình có nghiệm duy nhất: x1 = " + x1 + ", x2 = " + x2);
            } else {
                if (d1 == 0 && d2 == 0) {
                    System.out.println("Hệ phương trình có vô số nghiệm.");
                } else {
                    System.out.println("Hệ phương trình vô nghiệm.");
                }
            }
            
        } else if (luaChon == 3) {
            System.out.print("Nhập a, b, c: ");
            double a = scanner.nextDouble();
            double b = scanner.nextDouble();
            double c = scanner.nextDouble();
            
            if (a == 0) {
                System.out.println("Đây là phương trình bậc nhất. Nghiệm x = " + (-c / b));
            } else {
                double delta = b * b - 4 * a * c;
                if (delta > 0) {
                    double x1 = (-b + Math.sqrt(delta)) / (2 * a);
                    double x2 = (-b - Math.sqrt(delta)) / (2 * a);
                    System.out.println("Phương trình có 2 nghiệm phân biệt: x1 = " + x1 + ", x2 = " + x2);
                } else if (delta == 0) {
                    double x = -b / (2 * a);
                    System.out.println("Phương trình có nghiệm kép: x = " + x);
                } else {
                    System.out.println("Phương trình vô nghiệm (không có nghiệm thực).");
                }
            }
        } else {
            System.out.println("Lựa chọn không hợp lệ!");
        }
    }
}
