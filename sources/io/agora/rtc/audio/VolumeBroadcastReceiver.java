package io.agora.rtc.audio;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.lang.ref.WeakReference;

public class VolumeBroadcastReceiver extends BroadcastReceiver {
    private WeakReference<AudioDevice> mAudioDevice;

    public VolumeBroadcastReceiver(AudioDevice audioDevice) {
        this.mAudioDevice = new WeakReference<>(audioDevice);
    }

    public void onReceive(Context context, Intent intent) {
        AudioDevice audioDevice = this.mAudioDevice.get();
        if (audioDevice != null) {
            audioDevice.notifyPlayoutVolumeChange();
        }
    }
}
