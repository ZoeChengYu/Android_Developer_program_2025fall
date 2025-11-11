public class sep1804 {
    static class Account {
        private static int count = 0; // 用來產生自動編號
        private String accountNumber; // 帳號
        private String name;          // 姓名
        private int balance;          // 餘額

        // 建構子 (開戶)
        public Account(String name, int money) {
            count++;
            this.accountNumber = "Bank" + String.format("%03d", count);
            this.name = name;
            this.balance = money;
        }

        // 存款
        public void deposit(int amount) {
            balance += amount;
            System.out.println("您存入 " + amount + " 元！");
            show();
        }

        // 提款
        public void withdraw(int amount) {
            if (amount > balance) {
                System.out.println("想再提領 " + amount + " 元。");
                System.out.println("存款餘額不足！");
            } else {
                balance -= amount;
                System.out.println("您提領 " + amount + " 元！");
                show();
            }
        }

        // 查詢餘額
        public int checkBalance() {
            return balance;
        }

        // 顯示帳戶資訊
        public void show() {
            System.out.println("帳號: " + accountNumber);
            System.out.println("姓名: " + name);
            System.out.println("餘額: " + balance + " 元");
            System.out.println();
        }
    }

    // 主程式示範
    public static void main(String[] args) {
        // 開戶
        Account acc1 = new Account("王大同", 1000);
        System.out.println("您的帳戶訊息:");
        acc1.show();

        // 存款
        acc1.deposit(200);

        // 提款
        acc1.withdraw(500);

        // 嘗試提款超過餘額
        acc1.withdraw(1000);

        // 最後查詢帳戶
        System.out.println("最後帳戶資訊:");
        acc1.show();
    }
}