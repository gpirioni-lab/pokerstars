package androidx.work.impl;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.core.os.j;
import androidx.work.w;

public class d implements w {

    /* renamed from: a  reason: collision with root package name */
    private final Handler f7489a = j.a(Looper.getMainLooper());

    public void a(@NonNull Runnable runnable) {
        this.f7489a.removeCallbacks(runnable);
    }

    public void b(long j10, @NonNull Runnable runnable) {
        this.f7489a.postDelayed(runnable, j10);
    }
}
