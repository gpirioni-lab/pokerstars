package q2;

import android.media.session.MediaSessionManager$RemoteUserInfo;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    c f13858a;

    public b(@NonNull String str, int i10, int i11) {
        if (str == null) {
            throw new NullPointerException("package shouldn't be null");
        } else if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("packageName should be nonempty");
        } else if (Build.VERSION.SDK_INT >= 28) {
            this.f13858a = new d(str, i10, i11);
        } else {
            this.f13858a = new e(str, i10, i11);
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        return this.f13858a.equals(((b) obj).f13858a);
    }

    public int hashCode() {
        return this.f13858a.hashCode();
    }

    @RequiresApi
    public b(MediaSessionManager$RemoteUserInfo mediaSessionManager$RemoteUserInfo) {
        String a10 = d.a(mediaSessionManager$RemoteUserInfo);
        if (a10 == null) {
            throw new NullPointerException("package shouldn't be null");
        } else if (!TextUtils.isEmpty(a10)) {
            this.f13858a = new d(mediaSessionManager$RemoteUserInfo);
        } else {
            throw new IllegalArgumentException("packageName should be nonempty");
        }
    }
}
