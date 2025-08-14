package androidx.media.app;

import android.app.PendingIntent;
import android.support.v4.media.session.MediaSessionCompat;
import android.widget.RemoteViews;
import androidx.core.app.a0;
import androidx.core.app.t;

public class b extends a0.h {

    /* renamed from: e  reason: collision with root package name */
    int[] f6076e = null;

    /* renamed from: f  reason: collision with root package name */
    MediaSessionCompat.Token f6077f;

    /* renamed from: g  reason: collision with root package name */
    PendingIntent f6078g;

    public void b(t tVar) {
        a.d(tVar.a(), a.b(a.a(), this.f6076e, this.f6077f));
    }

    public RemoteViews d(t tVar) {
        return null;
    }

    public RemoteViews e(t tVar) {
        return null;
    }

    public b h(PendingIntent pendingIntent) {
        this.f6078g = pendingIntent;
        return this;
    }

    public b i(MediaSessionCompat.Token token) {
        this.f6077f = token;
        return this;
    }

    public b j(int... iArr) {
        this.f6076e = iArr;
        return this;
    }

    public b k(boolean z10) {
        return this;
    }
}
