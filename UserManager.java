package luyentap;

import java.util.Scanner;

public class UserManager {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String name = "";
        String email = "";
        String phone = "";
        String password = "";

        int choice;

        do {

            System.out.println("\n========== MENU ==========");
            System.out.println("1. Nhập tên người dùng");
            System.out.println("2. Chuẩn hóa tên");
            System.out.println("3. Kiểm tra email hợp lệ");
            System.out.println("4. Kiểm tra số điện thoại hợp lệ");
            System.out.println("5. Kiểm tra mật khẩu hợp lệ");
            System.out.println("6. Đảo ngược tên bằng StringBuilder");
            System.out.println("7. Nối chuỗi bằng StringBuffer");
            System.out.println("8. Thoát");
            System.out.print("Nhập lựa chọn: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                // ===== NHẬP THÔNG TIN =====
                case 1:

                    System.out.print("Nhập tên: ");
                    name = sc.nextLine();

                    System.out.print("Nhập email: ");
                    email = sc.nextLine();

                    System.out.print("Nhập số điện thoại: ");
                    phone = sc.nextLine();

                    System.out.print("Nhập mật khẩu: ");
                    password = sc.nextLine();

                    System.out.println("Nhập thông tin thành công!");

                    break;

                // ===== CHUẨN HÓA TÊN =====
                case 2:

                    name = name.trim().replaceAll("\\s+", " ");

                    String[] words = name.split(" ");

                    String result = "";

                    for (String word : words) {

                        result += Character.toUpperCase(word.charAt(0))
                                + word.substring(1).toLowerCase()
                                + " ";
                    }

                    System.out.println("Tên chuẩn hóa: " + result.trim());

                    break;

                // ===== KIỂM TRA EMAIL =====
                case 3:

                    String emailRegex =
                            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";

                    if (email.matches(emailRegex)) {
                        System.out.println("Email hợp lệ");
                    }

                    else {
                        System.out.println("Email không hợp lệ");
                    }

                    break;

                // ===== KIỂM TRA SĐT =====
                case 4:

                    String phoneRegex = "^0\\d{9}$";

                    if (phone.matches(phoneRegex)) {
                        System.out.println("Số điện thoại hợp lệ");
                    }

                    else {
                        System.out.println("Số điện thoại không hợp lệ");
                    }

                    break;

                // ===== KIỂM TRA PASSWORD =====
                case 5:

                    String passwordRegex =
                            "^(?=.*[a-z])" +
                                    "(?=.*[A-Z])" +
                                    "(?=.*\\d)" +
                                    "(?=.*[@#$!%])" +
                                    ".{8,}$";

                    if (password.matches(passwordRegex)) {
                        System.out.println("Mật khẩu hợp lệ");
                    }

                    else {
                        System.out.println("Mật khẩu không hợp lệ");
                    }

                    break;

                // ===== STRINGBUILDER =====
                case 6:

                    StringBuilder sb = new StringBuilder(name);

                    System.out.println("Tên đảo ngược: " + sb.reverse());

                    break;

                // ===== STRINGBUFFER =====
                case 7:

                    StringBuffer sf = new StringBuffer();

                    sf.append("Tên: ").append(name).append(" | ");
                    sf.append("Email: ").append(email).append(" | ");
                    sf.append("SĐT: ").append(phone);

                    System.out.println(sf);

                    break;

                // ===== THOÁT =====
                case 8:

                    System.out.println("Thoát chương trình!");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 8);

        sc.close();
    }
}