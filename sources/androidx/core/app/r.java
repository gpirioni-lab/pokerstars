package androidx.core.app;

import android.content.res.Configuration;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

public final class r {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f4378a;

    /* renamed from: b  reason: collision with root package name */
    private final Configuration f4379b;

    public r(boolean z10) {
        this.f4378a = z10;
        this.f4379b = null;
    }

    public boolean a() {
        return this.f4378a;
    }

    @RequiresApi
    public r(boolean z10, @NonNull Configuration configuration) {
        this.f4378a = z10;
        this.f4379b = configuration;
    }
}
