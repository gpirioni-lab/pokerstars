package s9;

import android.media.MediaPlayer;
import com.liveperson.infra.g;

public final /* synthetic */ class s implements MediaPlayer.OnPreparedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g f27940a;

    public /* synthetic */ s(g gVar) {
        this.f27940a = gVar;
    }

    public final void onPrepared(MediaPlayer mediaPlayer) {
        this.f27940a.onSuccess(Integer.valueOf(mediaPlayer.getDuration()));
    }
}
