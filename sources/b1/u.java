package b1;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.utils.h;
import androidx.core.content.l;
import androidx.core.util.a;
import androidx.core.util.i;
import java.util.concurrent.Executor;

@RequiresApi
public final class u {

    /* renamed from: a  reason: collision with root package name */
    private final Context f7949a;

    /* renamed from: b  reason: collision with root package name */
    private final o0 f7950b;

    /* renamed from: c  reason: collision with root package name */
    private final s f7951c;

    /* renamed from: d  reason: collision with root package name */
    private a<m1> f7952d;

    /* renamed from: e  reason: collision with root package name */
    private Executor f7953e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f7954f = false;

    u(@NonNull Context context, @NonNull o0 o0Var, @NonNull s sVar) {
        this.f7949a = h.a(context);
        this.f7950b = o0Var;
        this.f7951c = sVar;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Context a() {
        return this.f7949a;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public a<m1> b() {
        return this.f7952d;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Executor c() {
        return this.f7953e;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public s d() {
        return this.f7951c;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public o0 e() {
        return this.f7950b;
    }

    /* access modifiers changed from: package-private */
    public boolean f() {
        return this.f7954f;
    }

    @NonNull
    public x0 g(@NonNull Executor executor, @NonNull a<m1> aVar) {
        i.h(executor, "Listener Executor can't be null.");
        i.h(aVar, "Event listener can't be null");
        this.f7953e = executor;
        this.f7952d = aVar;
        return this.f7950b.u0(this);
    }

    @NonNull
    public u h() {
        if (l.b(this.f7949a, "android.permission.RECORD_AUDIO") != -1) {
            i.j(this.f7950b.G(), "The Recorder this recording is associated to doesn't support audio.");
            this.f7954f = true;
            return this;
        }
        throw new SecurityException("Attempted to enable audio for recording but application does not have RECORD_AUDIO permission granted.");
    }
}
