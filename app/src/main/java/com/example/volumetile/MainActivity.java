package com.example.volumetile;

import android.app.Activity;
import android.app.StatusBarManager;
import android.content.ComponentName;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(64, 64, 64, 64);

        TextView instructions = new TextView(this);
        instructions.setText("1. Pull down your notification bar.\n2. Tap the Edit (pencil) icon.\n3. Drag the 'Volume' tile into your active toggles.\n4. Tap the tile anytime to open the system volume slider.");
        instructions.setTextSize(16f);
        instructions.setPadding(0, 0, 0, 48);
        layout.addView(instructions);

        // Android 13+ supports one-tap tile addition directly from the app
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            Button addTileBtn = new Button(this);
            addTileBtn.setText("Add Volume Toggle to Quick Settings");
            addTileBtn.setOnClickListener(v -> {
                StatusBarManager sbm = getSystemService(StatusBarManager.class);
                if (sbm != null) {
                    sbm.requestAddTileService(
                            new ComponentName(this, VolumeTileService.class),
                            "Volume",
                            Icon.createWithResource(this, R.drawable.ic_volume),
                            getMainExecutor(),
                            result -> Toast.makeText(this, "Tile added!", Toast.LENGTH_SHORT).show()
                    );
                }
            });
            layout.addView(addTileBtn);
        }

        setContentView(layout);
    }
}
