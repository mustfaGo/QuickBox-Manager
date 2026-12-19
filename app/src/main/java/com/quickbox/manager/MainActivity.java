package com.quickbox.manager;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {
    int white = Color.WHITE;
    int cyan = Color.rgb(60, 210, 255);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(28, 45, 28, 24);
        page.setGravity(Gravity.CENTER_HORIZONTAL);
        page.setBackgroundColor(Color.rgb(13, 22, 38));

        TextView logo = new TextView(this);
        logo.setText("QUICKBOX");
        logo.setTextSize(30);
        logo.setTextColor(cyan);
        logo.setGravity(Gravity.CENTER);
        page.addView(logo);

        TextView subtitle = new TextView(this);
        subtitle.setText("لوحة إدارة سيرفر Minecraft");
        subtitle.setTextSize(17);
        subtitle.setTextColor(white);
        subtitle.setGravity(Gravity.CENTER);
        page.addView(subtitle);

        addButton(page, "📦 إدارة الصناديق", "إدارة الصناديق قريباً");
        addButton(page, "🎁 إدارة الجوائز", "إدارة الجوائز قريباً");
        addButton(page, "🔑 مفاتيح اللاعبين", "إدارة المفاتيح قريباً");
        addButton(page, "👥 اللاعبين", "إدارة اللاعبين قريباً");
        addButton(page, "⚙️ إعدادات الاتصال", "ربط السيرفر يحتاج إعداد QuickBoxBridge");

        TextView footer = new TextView(this);
        footer.setText("QuickBox Manager • Version 1.0");
        footer.setTextColor(Color.LTGRAY);
        footer.setGravity(Gravity.CENTER);
        page.addView(footer);

        setContentView(page);
    }

    void addButton(LinearLayout page, String title, String message) {
        Button button = new Button(this);
        button.setText(title);
        button.setTextColor(white);
        button.setAllCaps(false);
        button.setOnClickListener(v ->
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
        );
        page.addView(button, new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 65
        ));
    }
}
