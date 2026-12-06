
package com.basedbro.chess;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;

public class MainActivity extends Activity {

    private int bg = Color.rgb(15, 17, 24);
    private int panel = Color.rgb(27, 30, 40);
    private int accent = Color.rgb(120, 95, 255);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(28, 40, 28, 28);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setBackgroundColor(bg);

        TextView title = new TextView(this);
        title.setText("@basedbro Chess");
        title.setTextColor(Color.WHITE);
        title.setTextSize(28);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Chess analysis assistant");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setTextSize(14);
        subtitle.setGravity(Gravity.CENTER);
        root.addView(subtitle);

        TextView status = new TextView(this);
        status.setText("\nENGINE STATUS\nStockfish: not connected");
        status.setTextColor(Color.WHITE);
        status.setTextSize(16);
        status.setPadding(18, 24, 18, 24);
        status.setBackgroundColor(panel);

        LinearLayout.LayoutParams statusParams =
            new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            );
        statusParams.setMargins(0, 40, 0, 20);
        root.addView(status, statusParams);

        Button analyze = new Button(this);
        analyze.setText("ANALYZE POSITION");
        analyze.setTextColor(Color.WHITE);
        analyze.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(accent)
        );
        root.addView(analyze);

        Button overlay = new Button(this);
        overlay.setText("FLOATING WINDOW");
        root.addView(overlay);

        TextView footer = new TextView(this);
        footer.setText("\n@basedbro | Training & post-game analysis");
        footer.setTextColor(Color.GRAY);
        footer.setGravity(Gravity.CENTER);
        root.addView(footer);

        setContentView(root);
    }
}
