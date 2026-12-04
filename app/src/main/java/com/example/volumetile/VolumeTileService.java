package com.example.volumetile;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;

public class VolumeTileService extends TileService {

    @Override
    public void onStartListening() {
        super.onStartListening();
        Tile tile = getQsTile();
        if (tile != null) {
            tile.setState(Tile.STATE_INACTIVE);
            tile.updateTile();
        }
    }

    @Override
    public void onClick() {
        super.onClick();

        // Trigger the native system volume slider UI without changing volume level
        AudioManager audioManager = (AudioManager) getSystemService(Context.AUDIO_SERVICE);
        if (audioManager != null) {
            audioManager.adjustStreamVolume(
                    AudioManager.STREAM_MUSIC,
                    AudioManager.ADJUST_SAME,
                    AudioManager.FLAG_SHOW_UI
            );
        }

        // Collapse the notification shade on Android 12+ so you can immediately see & drag the slider
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            try {
                // Closing the panel ensures the system volume overlay isn't hidden behind quick settings
                android.content.Intent closeIntent = new android.content.Intent(android.content.Intent.ACTION_CLOSE_SYSTEM_DIALOGS);
                sendBroadcast(closeIntent);
            } catch (Exception ignored) {
            }
        }
    }
}
