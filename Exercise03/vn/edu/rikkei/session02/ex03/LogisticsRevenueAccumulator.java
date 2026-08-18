package vn.edu.rikkei.session02.ex03;

import java.util.Locale;
import java.util.Scanner;

public class LogisticsRevenueAccumulator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        double totalRevenue = 0;
        int validMonthsCount = 0;

        System.out.println(
                "--- THỐNG KÊ DOANH THU LOGISTICS 12 THÁNG (Đơn vị: Triệu VNĐ) ---");

        for (int month = 1; month <= 12; month++) {
            System.out.printf("Nhập doanh thu Tháng %d: ", month);
            double revenue = scanner.nextDouble();

            if (revenue < 100.0) {
                System.out.printf(
                        " Nhắc nhở: Tháng %d có doanh thu < 100M -> Bỏ qua thống kê bình quân.%n",
                        month);
                continue;
            }

            totalRevenue += revenue;
            validMonthsCount++;
        }

        double averageRevenue;

        if (validMonthsCount == 0) {
            averageRevenue = 0;
        } else {
            averageRevenue = totalRevenue / validMonthsCount;
        }

        String border = "+-------------------------------------------------------+";

        System.out.println();
        System.out.println(border);
        System.out.println("|           BÁO CÁO DOANH THU ĐẠT CHUẨN NĂM             |");
        System.out.println(border);
        System.out.printf("| %-38s %2d tháng %7s|%n",
                "Số tháng đạt tiêu chuẩn (>= 100M):", validMonthsCount, "");
        System.out.printf(Locale.US, "| %-34s %,8.2f Triệu VNĐ %1s|%n",
                "Tổng doanh thu hợp lệ:", totalRevenue, "");
        System.out.printf(Locale.US, "| %-34s %,8.2f Triệu VNĐ %1s|%n",
                "Doanh thu bình quân tháng:", averageRevenue, "");
        System.out.println(border);

        scanner.close();
    }
}
