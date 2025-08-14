package s9;

import android.media.MediaPlayer;

public final /* synthetic */ class u implements MediaPlayer.OnPreparedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w f27947a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f27948b;

    public /* synthetic */ u(w wVar, String str) {
        this.f27947a = wVar;
        this.f27948b = str;
    }

    public final void onPrepared(MediaPlayer mediaPlayer) {
        this.f27947a.w(this.f27948b, mediaPlayer);
    }
}
