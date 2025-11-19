import java.util.Scanner;

public class Demo01 {
    public static void main(String[] args) {
        final int Current_YEAR_2025 = 2025;
        String fullName;
        int age;
        Scanner sc = new Scanner(System.in);
        System.out.println("Moi ban nhap vao ho va ten : ");
        fullName = sc.nextLine();
        System.out.println("Moi bạn nhập vào tổi : ");
        age = sc.nextInt();

        System.out.println("Họ Và Tên : "+fullName);
        System.out.println("Nam Sinh : "+ (Current_YEAR_2025 - age));

        System.out.printf("\n Họ Va Tên %s",fullName);
        System.out.printf("\n Nam sinh %d",(Current_YEAR_2025 - age));
        System.out.printf("\n Ho Va Ten %s - Nam Sinh %d",fullName,(Current_YEAR_2025 - age));

    }
}
