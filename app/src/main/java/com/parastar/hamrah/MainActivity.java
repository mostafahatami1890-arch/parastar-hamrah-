package com.parastar.hamrah;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private LinearLayout layout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ScrollView scroll = new ScrollView(this);
        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(24, 28, 24, 28);
        layout.setGravity(Gravity.CENTER_HORIZONTAL);
        layout.setBackgroundColor(Color.rgb(240, 248, 250));
        scroll.addView(layout);
        setContentView(scroll);

        TextView title = new TextView(this);
        title.setText("پرستار همراه");
        title.setTextSize(30);
        title.setTextColor(Color.rgb(0, 100, 110));
        title.setGravity(Gravity.CENTER);
        title.setPadding(8, 24, 8, 12);
        layout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("راهنمای آموزشی و خدمات پرستاری");
        subtitle.setTextSize(16);
        subtitle.setTextColor(Color.DKGRAY);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(8, 8, 8, 24);
        layout.addView(subtitle);

        addButton("انواع داروها");
        addButton("انواع پانسمان‌ها");
        addButton("انواع اتصالات");
        addButton("اقدامات پرستاری");
        addButton("محاسبات دارویی");
        addButton("محاسبات قطره سرم");
        addButton("فروشگاه");
        addButton("درباره پرستار همراه");
    }

    private void addButton(String name) {
        Button button = new Button(this);
        button.setText(name);
        button.setTextSize(18);
        button.setTextColor(Color.WHITE);
        button.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.rgb(0, 130, 140)));
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(4, 8, 4, 8);
        layout.addView(button, params);
        button.setOnClickListener(v ->
            Toast.makeText(this, name + "؛ محتوای آموزشی در حال آماده‌سازی است.", Toast.LENGTH_SHORT).show()
        );
    }
}