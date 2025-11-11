package chengyu.ntut113590051.bmi;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;

        });
        EditText editcm = (EditText) findViewById(R.id.editTextcm);
        EditText editkg = (EditText) findViewById(R.id.editTextkg);
        Button button = (Button) findViewById(R.id.button);
        TextView Result = (TextView) findViewById(R.id.textResult);

        button.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                if(editcm.getText().toString().equals("")){
                    Toast.makeText(getApplicationContext(), "請輸入身高", Toast.LENGTH_SHORT).show();

               }else if(editkg.getText().toString().equals("")){
                    Toast.makeText(getApplicationContext(), "請輸入體重", Toast.LENGTH_SHORT).show();

               }else{
                   double kg = Double.parseDouble(editkg.getText().toString()); //體重(kg)
                   double cm = Double.parseDouble(editcm.getText().toString()); //身高(cm)
                   double m = cm / 100; // 身高(m)
                   double bmi = kg / (m * m);

                   // 1. 增加體位狀態判斷
                   String status;
                   if (bmi < 18.5) {
                       status = "體重過輕";
                   } else if (bmi < 24) {
                       status = "正常範圍";
                   } else if (bmi < 27) {
                       status = "過重";
                   } else if (bmi < 30) {
                       status = "輕度肥胖";
                   } else if (bmi < 35) {
                       status = "中度肥胖";
                   } else {
                       status = "重度肥胖";
                   }

                   // 準備新的結果字串 (使用 %.1f 來符合影片的小數點後一位)
                   String newResult = String.format("身高 %.1f cm, 體重 %.1f kg, BMI= %.1f (%s)", cm, kg, bmi, status);

                   // 2. 保留舊紀錄 (新紀錄在上方)
                   String oldResult = Result.getText().toString();
                   if (oldResult.equals("result")) { // "result" 是您 layout 上的預設文字
                       Result.setText(newResult);
                   } else {
                       Result.setText(newResult + "\n" + oldResult);
                   }
               }
            }

        });
    }
}