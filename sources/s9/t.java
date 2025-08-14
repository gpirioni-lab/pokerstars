package s9;

import android.media.MediaPlayer;

public final /* synthetic */ class t implements MediaPlayer.OnCompletionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w f27943a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f27944b;

    public /* synthetic */ t(w wVar, String str) {
        this.f27943a = wVar;
        this.f27944b = str;
    }

    public final void onCompletion(MediaPlayer mediaPlayer) {
        this.f27943a.v(this.f27944b, mediaPlayer);
    }
}
