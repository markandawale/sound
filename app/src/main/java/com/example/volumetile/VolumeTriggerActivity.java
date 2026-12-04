package com.example.volumetile;

import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.os.Bundle;

public class VolumeTriggerActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        AudioManager audioManager = (AudioManager) getSystemService(Context.AUDIO_SERVICE);
        if (audioManager != null) {
            // USE_DEFAULT_STREAM_TYPE lets Android automatically choose the active stream
            // (in-call volume during calls, alarm when ringing, media when playing, or ringtone when idle)
            audioManager.adjustSuggestedStreamVolume(
                    AudioManager.ADJUST_SAME,
                    AudioManager.USE_DEFAULT_STREAM_TYPE,
                    AudioManager.FLAG_SHOW_UI
            );
        }

        finish();
        overridePendingTransition(0, 0);
    }
}
