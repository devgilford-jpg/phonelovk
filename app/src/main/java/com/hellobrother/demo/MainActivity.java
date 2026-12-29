package com.hellobrother.demo;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(dp(28), dp(28), dp(28), dp(28));
        root.setBackgroundColor(Color.rgb(16, 24, 39));

        TextView eyebrow = new TextView(this);
        eyebrow.setText("CYBERSECURITY TRAINING DEMO");
        eyebrow.setTextColor(Color.rgb(128, 203, 196));
        eyebrow.setTextSize(14);
        eyebrow.setGravity(Gravity.CENTER);
        eyebrow.setTypeface(null, 1);
        add(root, eyebrow, 0, dp(24));

        TextView title = new TextView(this);
        title.setText(getString(R.string.screen_title));
        title.setTextColor(Color.rgb(255, 107, 107));
        title.setTextSize(30);
        title.setGravity(Gravity.CENTER);
        title.setTypeface(null, 1);
        add(root, title, 0, dp(22));

        TextView message = new TextView(this);
        message.setText(getString(R.string.screen_message));
        message.setTextColor(Color.WHITE);
        message.setTextSize(17);
        message.setGravity(Gravity.CENTER);
        add(root, message, 0, dp(30));

        Button exit = new Button(this);
        exit.setText(getString(R.string.exit_demo));
        exit.setOnClickListener(v -> finish());
        add(root, exit, 0, 0);

        setContentView(root);
    }

    private void add(LinearLayout parent, View child, int top, int bottom) {
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        params.topMargin = top;
        params.bottomMargin = bottom;
        parent.addView(child, params);
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
