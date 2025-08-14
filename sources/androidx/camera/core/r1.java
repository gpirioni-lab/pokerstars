package androidx.camera.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

@RequiresApi
public class r1 extends Exception {

    /* renamed from: a  reason: collision with root package name */
    private final int f2705a;

    public r1(int i10, @NonNull String str, @Nullable Throwable th2) {
        super(str, th2);
        this.f2705a = i10;
    }

    public int a() {
        return this.f2705a;
    }
}
