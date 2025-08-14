package b1;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.utils.d;
import androidx.core.util.i;
import java.util.concurrent.atomic.AtomicBoolean;

@RequiresApi
public final class x0 implements AutoCloseable {

    /* renamed from: a  reason: collision with root package name */
    private final AtomicBoolean f7969a;

    /* renamed from: b  reason: collision with root package name */
    private final o0 f7970b;

    /* renamed from: c  reason: collision with root package name */
    private final long f7971c;

    /* renamed from: d  reason: collision with root package name */
    private final s f7972d;

    /* renamed from: e  reason: collision with root package name */
    private final d f7973e;

    x0(@NonNull o0 o0Var, long j10, @NonNull s sVar, boolean z10) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.f7969a = atomicBoolean;
        d b10 = d.b();
        this.f7973e = b10;
        this.f7970b = o0Var;
        this.f7971c = j10;
        this.f7972d = sVar;
        if (z10) {
            atomicBoolean.set(true);
        } else {
            b10.c("stop");
        }
    }

    @NonNull
    static x0 a(@NonNull u uVar, long j10) {
        i.h(uVar, "The given PendingRecording cannot be null.");
        return new x0(uVar.e(), j10, uVar.d(), true);
    }

    @NonNull
    static x0 b(@NonNull u uVar, long j10) {
        i.h(uVar, "The given PendingRecording cannot be null.");
        return new x0(uVar.e(), j10, uVar.d(), false);
    }

    public void close() {
        m();
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public s d() {
        return this.f7972d;
    }

    /* access modifiers changed from: protected */
    public void finalize() throws Throwable {
        try {
            this.f7973e.d();
            m();
        } finally {
            super.finalize();
        }
    }

    /* access modifiers changed from: package-private */
    public long g() {
        return this.f7971c;
    }

    public void m() {
        this.f7973e.a();
        if (!this.f7969a.getAndSet(true)) {
            this.f7970b.x0(this);
        }
    }
}
