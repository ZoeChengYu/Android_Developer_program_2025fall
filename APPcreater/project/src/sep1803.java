import java.util.Scanner;

public class sep1803 {

    // 定義 Triangle 類別
    static class Triangle {
        private double a, b, c;  // 三邊長

        // 無參數建構子（預設為 0）
        public Triangle() {
            this.a = this.b = this.c = 0;
        }

        // 有參數建構子
        public Triangle(double a, double b, double c) {
            this.a = a;
            this.b = b;
            this.c = c;
        }

        // 檢查是否能構成三角形
        public boolean isValid() {
            return (a + b > c) && (a + c > b) && (b + c > a);
        }

        // 計算三角形面積（若合法）
        public double area() {
            if (!isValid()) {
                return 0; // 不合法三角形，回傳 0
            }
            double s = (a + b + c) / 2.0;
            return Math.sqrt(s * (s - a) * (s - b) * (s - c));
        }

        // 輸出三角形資訊
        public void printInfo() {
            if (isValid()) {
                System.out.printf("三角形邊長: a=%.2f, b=%.2f, c=%.2f%n", a, b, c);
                System.out.printf("三角形面積: %.2f%n", area());
            } else {
                System.out.println("輸入的邊長無法構成三角形！");
            }
        }
    }

    // 主程式
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("請輸入三角形邊長 a: ");
        double a = sc.nextDouble();
        System.out.print("請輸入三角形邊長 b: ");
        double b = sc.nextDouble();
        System.out.print("請輸入三角形邊長 c: ");
        double c = sc.nextDouble();

        Triangle t = new Triangle(a, b, c);
        t.printInfo();

        sc.close();
    }
}
