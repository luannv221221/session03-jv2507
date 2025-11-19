import java.util.Scanner;

public class Demo03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Khai bao bien
        int totalStudent = 0;
        float totalMarks = 0;
        float maxMark = Float.MIN_VALUE; //  gia tri nho nhat cua du lieu float
        float minMark = Float.MAX_VALUE; // Gia tri lon nhat cua kieu du lieu float
        do {
            System.out.println("\n==================MENU===============");
            System.out.println("\n 1. Nhập điểm học viên");
            System.out.println("\n 2. Hiển thị thống kê");
            System.out.println("\n 3. Thoat");
            System.out.println("\n Moi ban lua chon 1 - 3");
            int choice = sc.nextInt();
            switch (choice) {
                    case 1:
                        boolean isExit = true;
                        System.out.println("Moi ban nhap vao diem cua sinh vien ");
                        do {
                            float mark = sc.nextFloat();
                            if(mark == -1){
                                isExit = false;
                            }
                            else {
                                if(mark >= 0 && mark <=10){
                                    if(mark < 5 ){
                                        System.out.println("Xep Loai : Yeu");
                                    } else if (mark < 7) {
                                        System.out.println("Xep Loai : TB");
                                    } else if (mark < 8) {
                                        System.out.println("Xep Loai : Kha");
                                    } else  if (mark < 9) {
                                        System.out.println("Xep Loai : Gioi ");
                                    } else {
                                        System.out.println("Xep Loai : Xuat sac");
                                    }
                                    // tinh tong sv
                                    totalStudent ++;
                                    // tinh tong diem
                                    totalMarks += mark;
                                    // diem cao nhat
                                    if(maxMark < mark){
                                        maxMark = mark;
                                    }
                                    // diem min
                                    if(minMark > mark){
                                        minMark = mark;
                                    }
                                    } else {
                                        System.err.println("Diem phai tu 0 - 10 VUI LONG NHAP LAI");
                                    }
                            }
                        }while(isExit);

                        break;
                    case 2:
                        if(totalStudent == 0){
                            System.out.println("Chưa có dữ liệu");
                        } else {
                            System.out.println("Số học viên đã nhập : "+totalStudent);
                            System.out.println("Diem TB : "+(totalMarks/totalStudent));
                            System.out.println("Điểm cao nhất : "+maxMark);
                            System.out.println("Điểm thấp nhất : "+minMark);
                        }
                        break;
                    case 3:
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Vui long chon 1-4");
            }
        } while (true);

    }
}
