public class sep1801 {
    public static void main(String[] args) {
        String data = """
        int[][] ary = {
                {1, 1, 1, 1, 1, 1, 1, 1, 1},
                {1, 1, 0, 0, 0, 0, 0, 0, 1},
                {1, 0, 1, 0, 0, 0, 0, 1, 1},
                {1, 0, 0, 1, 0, 0, 1, 1, 1},
                {1, 1, 1, 1, 1, 1, 1, 1, 1},
                {1, 0, 0, 1, 0, 0, 1, 1, 1},
                {1, 0, 1, 0, 0, 0, 0, 1, 1},
                {1, 1, 0, 0, 0, 0, 0, 0, 1},
                {1, 1, 1, 1, 1, 1, 1, 1, 1}
        };
        """;

        // 移除多餘的符號與空格，並將每行的陣列內容連接起來
        String result = data.replaceAll("int\\[\\]\\[\\] ary = |\\{|\\}|\\s|,", "");

        // 分割字串，重新格式化以加入換行符號
        StringBuilder formattedResult = new StringBuilder();
        int lineLength = 9; // 每行的數字數量為9個
        for (int i = 0; i < result.length(); i += lineLength) {
            if (i + lineLength <= result.length()) {
                formattedResult.append(result.substring(i, i + lineLength));
                // 在每行結尾加上換行符號，除了最後一行
                if (i + lineLength < result.length()) {
                    formattedResult.append("\n");
                }
            }
        }

        System.out.println(formattedResult.toString());
    }
}