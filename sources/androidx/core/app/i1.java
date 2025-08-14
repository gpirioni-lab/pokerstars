package androidx.core.app;

import android.content.res.Configuration;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

public final class i1 {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f4353a;

    /* renamed from: b  reason: collision with root package name */
    private final Configuration f4354b;

    public i1(boolean z10) {
        this.f4353a = z10;
        this.f4354b = null;
    }

    public boolean a() {
        return this.f4353a;
    }

    @RequiresApi
    public i1(boolean z10, @NonNull Configuration configuration) {
        this.f4353a = z10;
        this.f4354b = configuration;
    }
}
