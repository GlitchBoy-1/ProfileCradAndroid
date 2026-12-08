package com.example.profilecard;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import android.app.Activity;

public class MainActivity extends Activity {
    private EditText nameInput, roleInput;
    private RadioGroup styleGroup;
    private Switch darkSwitch;
    private TextView avatarText;
    private int avatarIndex = 0;
    private final String[] avatars = {"👤", "🙂", "🧑", "👨‍💻"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nameInput = findViewById(R.id.nameInput);
        roleInput = findViewById(R.id.roleInput);
        styleGroup = findViewById(R.id.styleGroup);
        darkSwitch = findViewById(R.id.darkSwitch);
        avatarText = findViewById(R.id.avatarText);
        Button createButton = findViewById(R.id.createButton);
        Button previousAvatar = findViewById(R.id.previousAvatar);
        Button nextAvatar = findViewById(R.id.nextAvatar);

        previousAvatar.setOnClickListener(v -> changeAvatar(-1));
        nextAvatar.setOnClickListener(v -> changeAvatar(1));

        darkSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            int background = isChecked ? Color.rgb(28, 38, 43) : Color.WHITE;
            int foreground = isChecked ? Color.WHITE : Color.rgb(35, 45, 50);
            findViewById(R.id.mainRoot).setBackgroundColor(background);
            setTextColor(R.id.fullNameLabel, foreground);
            setTextColor(R.id.roleLabel, foreground);
            setTextColor(R.id.styleLabel, foreground);
            setTextColor(R.id.darkLabel, foreground);
        });

        createButton.setOnClickListener(v -> createCard());
    }

    private void changeAvatar(int direction) {
        avatarIndex = (avatarIndex + direction + avatars.length) % avatars.length;
        avatarText.setText(avatars[avatarIndex]);
    }

    private void setTextColor(int id, int color) {
        ((TextView) findViewById(id)).setTextColor(color);
    }

    private void createCard() {
        String name = nameInput.getText().toString().trim();
        String role = roleInput.getText().toString().trim();

        if (name.isEmpty()) {
            nameInput.setError("Please enter your full name");
            nameInput.requestFocus();
            return;
        }
        if (role.isEmpty()) {
            roleInput.setError("Please enter a role or bio");
            roleInput.requestFocus();
            return;
        }

        int checkedId = styleGroup.getCheckedRadioButtonId();
        String style = "Modern";
        if (checkedId == R.id.classicRadio) style = "Classic";
        else if (checkedId == R.id.colorfulRadio) style = "Colorful";

        Intent intent = new Intent(this, PreviewActivity.class);
        intent.putExtra("name", name);
        intent.putExtra("role", role);
        intent.putExtra("style", style);
        intent.putExtra("dark", darkSwitch.isChecked());
        intent.putExtra("avatar", avatars[avatarIndex]);
        startActivity(intent);
    }
}
