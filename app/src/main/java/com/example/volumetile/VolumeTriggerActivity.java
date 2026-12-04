package com.example.volumetile;

import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

public class VolumeTriggerActivity extends Activity {

    private boolean triggered = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus && !triggered) {
            triggered = true;

            AudioManager audioManager = (AudioManager) getSystemService(Context.AUDIO_SERVICE);
            if (audioManager != null) {
                audioManager.adjustSuggestedStreamVolume(
                        AudioManager.ADJUST_SAME,
                        AudioManager.USE_DEFAULT_STREAM_TYPE,
                        AudioManager.FLAG_SHOW_UI
                );
            }

            // Wait 150ms so Funtouch OS / OriginOS renders the volume slider on top before closing
            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                finish();
                overridePendingTransition(0, 0);
            }, 150);
        }
    }
}
