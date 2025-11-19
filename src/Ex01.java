import java.util.Scanner;

public class Ex01 {
    public static void main(String[] args) {
        // Khai bao bien
        String customerName;
        String productName;
        double productPrice;
        int quantity;
        boolean hasMemberShipCard;
        final double VAT_RATE = 0.08;
        final double DISCOUNT_RATE = 0.10;
        Scanner input = new Scanner(System.in);
        System.out.println("Nhap vao ten khach hang : ");
        customerName = input.nextLine();
        System.out.println("Nhap vao ten san pham : ");
        productName = input.nextLine();
        System.out.println("Nhap vao gia san pham : ");
        productPrice = input.nextDouble();
        System.out.println("Nhap vao so luong san pham : ");
        quantity = input.nextInt();
        System.out.println("Nhap vao has membership card (true|false) : ");
        hasMemberShipCard = input.nextBoolean();
        double totalPrice = productPrice * quantity;
        double vatAmount = VAT_RATE * totalPrice;
        double discountedPrice = hasMemberShipCard ? (totalPrice * DISCOUNT_RATE) : 0;
        double payment = (totalPrice - discountedPrice) + vatAmount;
        System.out.println("Khach Hang " + customerName);
        System.out.println("Ten San pham " + productName);
        System.out.println("Gia San pham " + productPrice);
        System.out.println("So Luong " + quantity);
        System.out.println("Thanh Tien " + totalPrice);
        System.out.println("Giam Gia" + discountedPrice);
        System.out.println("Giam VAT" + vatAmount);
        System.out.println("Tong Thanh Toan " + payment);

    }
}
