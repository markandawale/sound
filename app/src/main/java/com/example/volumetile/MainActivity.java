package com.example.volumetile;

import android.app.Activity;
import android.os.Bundle;
import android.media.AudioManager;
import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(32, 48, 32, 32);

        TextView title = new TextView(this);
        title.setText("Sound Volume Tile");
        title.setTextSize(24);
        layout.addView(title);

        TextView info = new TextView(this);
        info.setText("Add the Volume tile from Quick Settings to control media volume.");
        info.setTextSize(16);
        layout.addView(info);

        AudioManager audioManager =
                (AudioManager) getSystemService(Context.AUDIO_SERVICE);
        TextView volume = new TextView(this);
        int current = audioManager.getStreamVolume(AudioManager.STREAM_MUSIC);
        int max = audioManager.getStreamMaxVolume(AudioManager.STREAM_MUSIC);
        volume.setText("Current media volume: " + current + " / " + max);
        volume.setTextSize(18);
        layout.addView(volume);

        setContentView(layout);
    }
}
