package chengyu.ntut113590051.midterm_113590051; // 你的 package 名稱

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Arrays;
import java.util.Comparator;

public class MainActivity extends AppCompatActivity {

    // 題目要求，使用你的真實姓名
    private final String MY_NAME = "楊承諭";

    // 1. 定義 UI 元件變數
    private TextView tvTitle, tvOutput;
    private Button btnShowAll, btnFirst, btnPrev, btnNext, btnLast, btnSort;
    private EditText etSubjectNumber;
    private CheckBox cbShowAll;

    // 2. 儲存成績資料的陣列 (使用題目建議的 Class)
    private Score[] scoresData;
    private int currentIndex = 0; // 用於追蹤 "Prev", "Next" 的目前筆數

    /**
     * 題目建議的內部類別 (Class)，用於儲存每筆成績資料
     */
    private class Score {
        String name;
        int[] score;

        // 建構子，方便建立物件
        Score(String name, int[] score) {
            this.name = name;
            this.score = score;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {

            // --- 這裡是修正後的地方 ---
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            // --------------------------

            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 3. 呼叫我們自訂的初始化方法
        findViews();      // 連結 UI 元件
        initData();       // 初始化成績資料
        setupListeners(); // 設定所有按鈕的點擊事件

        // 修正標題 (使用 MY_NAME 常數)
        tvTitle.setText("楊承諭 成績檢視APP");
    }

    /**
     * 連結所有 activity_main.xml 中的 UI 元件
     */
    private void findViews() {
        tvTitle = findViewById(R.id.textView);
        tvOutput = findViewById(R.id.textView2);

        btnShowAll = findViewById(R.id.button1);
        btnFirst = findViewById(R.id.button2);
        btnPrev = findViewById(R.id.button3);
        btnNext = findViewById(R.id.button4);
        btnLast = findViewById(R.id.button5);
        btnSort = findViewById(R.id.button6);

        etSubjectNumber = findViewById(R.id.editTextNumber);
        cbShowAll = findViewById(R.id.checkBox);
    }

    /**
     * 初始化成績資料，將原始字串轉換為 Score[] 陣列
     */
    private void initData() {
        // 原始成績資料 (已將 "你名字" 換成 MY_NAME)
        String[] rawData = {
                "成婉財 27 91 21 33 13",
                "翁雅婷 96 90 40 55 69",
                "袁維茹 38 85 72 13 34",
                "黃士哲 81 40 24 93 79",
                "郭珮珊 72 33 32 83 73",
                "陳儀琬 78 55 22 41 62",
                "李碧彥 30 48 13 93 70",
                "梁健玉 23 89 10 44 24",
                "許雅淑 90 11 33 27 67",
                "蕭宛新 29 64 64 90 43",
                "楊承諭 81 64 52 73 98" // 使用 MY_NAME 常數
        };

        // 初始化 Score 陣列
        scoresData = new Score[rawData.length];

        // 透過迴圈解析資料
        for (int i = 0; i < rawData.length; i++) {
            String[] parts = rawData[i].split(" "); // 用空白分割
            String name = parts[0];
            int[] scores = new int[5];
            for (int j = 0; j < 5; j++) {
                scores[j] = Integer.parseInt(parts[j + 1]);
            }
            scoresData[i] = new Score(name, scores); // 建立 Score 物件並存入
        }

        // 預設顯示第一筆 (避免一開始 tvOutput 是 "TextView")
        //displayCurrentRecord(false);
    }

    /**
     * 集中設定所有按鈕的 OnClickListener
     */
    private void setupListeners() {
        // 按鈕: 顯示全部成績資料
        btnShowAll.setOnClickListener(v -> showAllData());

        // 按鈕: First
        btnFirst.setOnClickListener(v -> showFirst());

        // 按鈕: Prev
        btnPrev.setOnClickListener(v -> showPrev());

        // 按鈕: Next
        btnNext.setOnClickListener(v -> showNext());

        // 按鈕: Last
        btnLast.setOnClickListener(v -> showLast());

        // 按鈕: 科目排序
        btnSort.setOnClickListener(v -> performSort());
    }

    // --- 按鈕功能實作 ---

    /**
     * 1. 顯示全部成績資料 (原始順序，無總分)
     */
    private void showAllData() {
        StringBuilder sb = new StringBuilder();
        for (Score s : scoresData) {
            sb.append(s.name)
                    .append(" ")
                    .append(scoresToString(s.score))
                    .append("\n");
        }
        tvOutput.setText(sb.toString());
    }

    /**
     * 2. 顯示第一筆 (有總分)
     */
    private void showFirst() {
        currentIndex = 0;
        displayCurrentRecord(true); // true = 顯示總分
    }

    /**
     * 3. 顯示前一筆 (有總分)
     */
    private void showPrev() {
        if (currentIndex > 0) {
            currentIndex--;
            displayCurrentRecord(true);
        } else {
            // 已經是第一筆
            Toast.makeText(this, "已到達第一筆！", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * 4. 顯示下一筆 (有總分)
     */
    private void showNext() {
        if (currentIndex < scoresData.length - 1) {
            currentIndex++;
            displayCurrentRecord(true);
        } else {
            // 已經是最後一筆
            Toast.makeText(this, "已到達最後一筆！", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * 5. 顯示最後一筆 (有總分)
     */
    private void showLast() {
        currentIndex = scoresData.length - 1;
        displayCurrentRecord(true);
    }

    /**
     * 6. 執行科目排序
     */
    private void performSort() {
        String input = etSubjectNumber.getText().toString();

        // 規則 1: 尚未輸入科目
        if (input.isEmpty()) {
            showEmptyInputDialog(); // [修改點] 改為呼叫 showEmptyInputDialog()
            return;
        }

        int subjectIndex; // 科目 (1-5)
        try {
            subjectIndex = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            // 輸入非數字 (也算範圍外)
            showSubjectErrorDialog();
            return;
        }

        // 規則 2: 輸入科目數字超過範圍
        if (subjectIndex < 1 || subjectIndex > 5) {
            showSubjectErrorDialog();
            return;
        }

        // 規則 3 & 4: 符合規則，執行排序
        int sortKey = subjectIndex - 1; // 轉換成 0-based 索引
        boolean showAllScores = cbShowAll.isChecked();

        // 排序: 使用題目提示的 "索引陣列" 做法 (不更動原始 scoresData)
        Integer[] indices = new Integer[scoresData.length];
        for (int i = 0; i < indices.length; i++) {
            indices[i] = i; // 儲存原始索引 0, 1, 2...
        }

        // 依指定科目分數(高 -> 低)排序 "索引"
        Arrays.sort(indices, (i1, i2) -> {
            int score1 = scoresData[i1].score[sortKey];
            int score2 = scoresData[i2].score[sortKey];
            return Integer.compare(score2, score1); // score2.compareTo(score1) 才是遞減
        });

        // 建立排序後的顯示字串
        StringBuilder sb = new StringBuilder();

        // --- 【!! 依照新需求加入的標題 !!】 ---
        sb.append("第 ").append(subjectIndex).append(" 科的成績排序：\n"); // <-- 點這裡，就是加這行
        // -------------------------------------

        for (int index : indices) {
            Score s = scoresData[index];
            sb.append(s.name).append(" ");

            if (showAllScores) {
                // 規則 4: 顯示所有科目，排序科加括號
                for (int j = 0; j < s.score.length; j++) {
                    if (j == sortKey) {
                        sb.append("(").append(s.score[j]).append(") ");
                    } else {
                        sb.append(s.score[j]).append(" ");
                    }
                }
            } else {
                // 規則 3: 只顯示人名與該科成績
                sb.append(s.score[sortKey]);
            }
            sb.append("\n");
        }
        tvOutput.setText(sb.toString());
    }


    // --- 輔助方法 (Helper Methods) ---

    /**
     * 顯示 "無此科目！" 的 AlertDialog
     */
    private void showEmptyInputDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("來自 " + MY_NAME + " 的提醒！") // Title 與另一個 Dialog 保持一致
                .setMessage("請先輸入科目！")
                .setPositiveButton("OK", (dialog, which) -> dialog.dismiss())
                .show();
    }
    private void showSubjectErrorDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("來自 " + MY_NAME + " 的提醒！") // 題目要求的 Title
                .setMessage("無此科目！")
                .setPositiveButton("OK", (dialog, which) -> dialog.dismiss())
                .show();
    }

    /**
     * 輔助方法: 顯示 currentIndex 所在的該筆資料
     * @param showTotal 是否要加上總分 (e.g., " => 185")
     */
    private void displayCurrentRecord(boolean showTotal) {
        if (scoresData == null || scoresData.length == 0) {
            return; // 資料尚未初始化
        }

        Score s = scoresData[currentIndex];
        String output = s.name + " " + scoresToString(s.score);

        if (showTotal) {
            output += " => " + calculateTotal(s.score);
        }

        tvOutput.setText(output);
    }

    /**
     * 輔助方法: 將 int[] 轉為 "27 91 21 33 13" 格式的字串
     */
    private String scoresToString(int[] scores) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < scores.length; i++) {
            sb.append(scores[i]);
            if (i < scores.length - 1) {
                sb.append(" ");
            }
        }
        return sb.toString();
    }

    /**
     * 輔助方法: 計算 int[] 的總分
     */
    private int calculateTotal(int[] scores) {
        int total = 0;
        for (int score : scores) {
            total += score;
        }
        return total;
    }
}