package q2;

import android.media.session.MediaSessionManager$RemoteUserInfo;
import androidx.annotation.RequiresApi;

@RequiresApi
final class d extends e {

    /* renamed from: d  reason: collision with root package name */
    final MediaSessionManager$RemoteUserInfo f13859d;

    d(String str, int i10, int i11) {
        super(str, i10, i11);
        this.f13859d = new MediaSessionManager$RemoteUserInfo(str, i10, i11);
    }

    static String a(MediaSessionManager$RemoteUserInfo mediaSessionManager$RemoteUserInfo) {
        return mediaSessionManager$RemoteUserInfo.getPackageName();
    }

    d(MediaSessionManager$RemoteUserInfo mediaSessionManager$RemoteUserInfo) {
        super(mediaSessionManager$RemoteUserInfo.getPackageName(), mediaSessionManager$RemoteUserInfo.getPid(), mediaSessionManager$RemoteUserInfo.getUid());
        this.f13859d = mediaSessionManager$RemoteUserInfo;
    }
}
