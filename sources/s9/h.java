package s9;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import u7.c;

public abstract class h extends BroadcastReceiver {
    /* access modifiers changed from: protected */
    public abstract void a();

    public void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            c.f17176a.a("DetectHeadsetUnpluggedBroadcastReceiver", "onReceive: headset unplugged");
            a();
        }
    }
}
