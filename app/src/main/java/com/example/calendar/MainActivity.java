package com.example.calendar;

import android.os.Bundle;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    private TextView txtMonthYear;
    private Button btnPrev, btnNext;
    private GridLayout gridCalendar;
    private Calendar calendar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtMonthYear = findViewById(R.id.txtMonthYear);
        btnPrev = findViewById(R.id.btnPrev);
        btnNext = findViewById(R.id.btnNext);
        gridCalendar = findViewById(R.id.gridCalendar);

        calendar = Calendar.getInstance();

        // Hiển thị lịch ban đầu
        showCalendar();

        // Nút chuyển tháng
        btnPrev.setOnClickListener(v -> {
            calendar.add(Calendar.MONTH, -1);
            showCalendar();
        });

        btnNext.setOnClickListener(v -> {
            calendar.add(Calendar.MONTH, 1);
            showCalendar();
        });
    }

    private void showCalendar() {
        // Xóa các ô cũ
        gridCalendar.removeAllViews();

        // Hiển thị tháng/năm
        int month = calendar.get(Calendar.MONTH);
        int year = calendar.get(Calendar.YEAR);
        txtMonthYear.setText("Tháng " + (month + 1) + " / " + year);

        // Thêm tiêu đề ngày trong tuần (CN -> T7)
        String[] days = {"CN","T2","T3","T4","T5","T6","T7"};
        for (String d : days) {
            TextView tv = new TextView(this);
            tv.setText(d);
            tv.setTextSize(16);
            tv.setPadding(8,8,8,8);
            gridCalendar.addView(tv);
        }

        // Tìm ngày đầu tiên của tháng
        Calendar tempCal = (Calendar) calendar.clone();
        tempCal.set(Calendar.DAY_OF_MONTH, 1);
        int firstDayOfWeek = tempCal.get(Calendar.DAY_OF_WEEK); // Chủ nhật = 1

        // Số ngày trong tháng
        int daysInMonth = tempCal.getActualMaximum(Calendar.DAY_OF_MONTH);

        // Thêm ô trống trước ngày 1
        for (int i = 1; i < firstDayOfWeek; i++) {
            TextView empty = new TextView(this);
            empty.setText(" ");
            empty.setPadding(8,8,8,8);
            gridCalendar.addView(empty);
        }

        // Thêm các ngày trong tháng
        for (int day = 1; day <= daysInMonth; day++) {
            TextView tv = new TextView(this);
            tv.setText(String.valueOf(day));
            tv.setPadding(16,16,16,16);
            gridCalendar.addView(tv);
        }
    }
}