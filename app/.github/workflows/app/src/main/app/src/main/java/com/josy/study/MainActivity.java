
package com.josy.study;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {

    LinearLayout layout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);
        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(24, 35, 24, 30);
        layout.setBackgroundColor(Color.rgb(10, 18, 38));

        scroll.addView(layout);
        setContentView(scroll);

        TextView title = new TextView(this);
        title.setText("𝖏𝖔𝖘𝖞 𝖘𝖙𝖚𝖉𝖞 📚");
        title.setTextSize(30);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("GRADE 9 • STUDY LIBRARY");
        subtitle.setTextColor(Color.CYAN);
        subtitle.setTextSize(14);
        subtitle.setGravity(Gravity.CENTER);
        layout.addView(subtitle);

        addSpace();

        addSubject("📖  HISTORY", "Learn Ethiopian and World History");
        addSubject("🌍  GEOGRAPHY", "Explore Geography lessons");
        addSubject("⚖️  CITIZENSHIP", "Study Citizenship education");

        TextView footer = new TextView(this);
        footer.setText("\nMade with ❤️ by JOSY");
        footer.setTextColor(Color.LTGRAY);
        footer.setGravity(Gravity.CENTER);
        layout.addView(footer);
    }

    void addSpace() {
        View space = new View(this);
        layout.addView(space, new LinearLayout.LayoutParams(
            1, 35
        ));
    }

    void addSubject(String name, String description) {
        TextView heading = new TextView(this);
        heading.setText(name);
        heading.setTextSize(21);
        heading.setTextColor(Color.WHITE);
        heading.setPadding(20, 22, 20, 10);
        heading.setBackgroundColor(Color.rgb(25, 43, 75));
        layout.addView(heading);

        TextView detail = new TextView(this);
        detail.setText(description);
        detail.setTextSize(14);
        detail.setTextColor(Color.LTGRAY);
        detail.setPadding(20, 15, 20, 22);
        detail.setBackgroundColor(Color.rgb(25, 43, 75));
        layout.addView(detail);

        addSpace();
    }
}
