package androidx.work;

import android.app.Notification;
import androidx.annotation.NonNull;

public final class h {

    /* renamed from: a  reason: collision with root package name */
    private final int f7401a;

    /* renamed from: b  reason: collision with root package name */
    private final int f7402b;

    /* renamed from: c  reason: collision with root package name */
    private final Notification f7403c;

    public h(int i10, @NonNull Notification notification, int i11) {
        this.f7401a = i10;
        this.f7403c = notification;
        this.f7402b = i11;
    }

    public int a() {
        return this.f7402b;
    }

    @NonNull
    public Notification b() {
        return this.f7403c;
    }

    public int c() {
        return this.f7401a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h.class != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f7401a == hVar.f7401a && this.f7402b == hVar.f7402b) {
            return this.f7403c.equals(hVar.f7403c);
        }
        return false;
    }

    public int hashCode() {
        return (((this.f7401a * 31) + this.f7402b) * 31) + this.f7403c.hashCode();
    }

    public String toString() {
        return "ForegroundInfo{" + "mNotificationId=" + this.f7401a + ", mForegroundServiceType=" + this.f7402b + ", mNotification=" + this.f7403c + '}';
    }
}
