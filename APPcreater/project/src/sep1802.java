public class sep1802 {

    public static void main(String[] args) {
        String part2 = """
            111111111
            110000001
            101000011
            100100111
            111111111
            100100111
            101000011
            110000001
            111111111
            """;

        // 使用換行符號 "\n" 將字串拆解成多行
        String[] lines = part2.trim().split("\n");

        // 取得陣列的維度
        int rows = lines.length;
        if (rows == 0) {
            System.out.println("No data found.");
            return;
        }
        int cols = lines[0].length();

        // 宣告一個新的二維整數陣列
        int[][] ary = new int[rows][cols];

        // 逐行、逐個字元地將字串轉換為整數，並存入陣列中
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                // 從字串中取出字元，並將其轉換為整數
                ary[i][j] = Character.getNumericValue(lines[i].charAt(j));
            }
        }

        // 印出結果，確認轉換是否成功
        System.out.println("int[][] ary = {");
        for (int i = 0; i < rows; i++) {
            System.out.print("\t{");
            for (int j = 0; j < cols; j++) {
                System.out.print(ary[i][j]);
                if (j < cols - 1) {
                    System.out.print(", ");
                }
            }
            System.out.print("}");
            if (i < rows - 1) {
                System.out.println(",");
            }
        }
        System.out.println("\n};");
    }
}