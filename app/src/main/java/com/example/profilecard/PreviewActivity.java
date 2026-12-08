package com.example.profilecard;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.app.Activity;

public class PreviewActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_preview);

        String name = getIntent().getStringExtra("name");
        String role = getIntent().getStringExtra("role");
        String style = getIntent().getStringExtra("style");
        String avatar = getIntent().getStringExtra("avatar");
        boolean dark = getIntent().getBooleanExtra("dark", false);

        TextView avatarView = findViewById(R.id.previewAvatar);
        TextView nameView = findViewById(R.id.previewName);
        TextView roleView = findViewById(R.id.previewRole);
        TextView cardView = findViewById(R.id.profileCard);
        TextView statusView = findViewById(R.id.statusText);
        Button editButton = findViewById(R.id.editButton);

        avatarView.setText(avatar == null ? "👤" : avatar);
        nameView.setText(name == null ? "" : name.toUpperCase());
        roleView.setText(role == null ? "" : role.toUpperCase());

        int background;
        int foreground;
        if ("Classic".equals(style)) {
            background = Color.rgb(238, 238, 238);
            foreground = Color.rgb(45, 55, 60);
        } else if ("Colorful".equals(style)) {
            background = Color.rgb(47, 105, 190);
            foreground = Color.WHITE;
        } else {
            background = Color.rgb(43, 58, 64);
            foreground = Color.WHITE;
        }

        if (dark && "Classic".equals(style)) {
            background = Color.rgb(43, 53, 58);
            foreground = Color.WHITE;
        }

        cardView.setBackgroundColor(background);
        nameView.setTextColor(foreground);
        roleView.setTextColor(foreground);
        avatarView.setTextColor(foreground);
        statusView.setTextColor(foreground);

        editButton.setOnClickListener(v -> finish());
    }
}
