package androidx.camera.camera2.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.t1;
import androidx.camera.core.impl.m2;
import androidx.camera.core.impl.n2;
import androidx.camera.core.impl.p2;
import androidx.core.util.i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@RequiresApi
public class e1 implements m2 {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final t1 f1712a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final List<p2> f1713b;

    /* renamed from: c  reason: collision with root package name */
    private volatile boolean f1714c = false;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private volatile n2 f1715d;

    public e1(@NonNull t1 t1Var, @NonNull List<p2> list) {
        boolean z10 = false;
        z10 = t1Var.f2025l == t1.e.OPENED ? true : z10;
        i.b(z10, "CaptureSession state must be OPENED. Current state:" + t1Var.f2025l);
        this.f1712a = t1Var;
        this.f1713b = Collections.unmodifiableList(new ArrayList(list));
    }

    public void a() {
        this.f1714c = true;
    }

    public void b(@Nullable n2 n2Var) {
        this.f1715d = n2Var;
    }
}
