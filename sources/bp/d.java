package bp;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import pk.b;
import rj.j;
import zo.a;

public abstract class d implements e {

    /* renamed from: d  reason: collision with root package name */
    private static final String f41459d = "d";

    /* renamed from: a  reason: collision with root package name */
    private boolean f41460a = true;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final b<a> f41461b = b.B();
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final b<String> f41462c = b.B();

    private rj.b h() {
        return rj.b.f(new a(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object i(String str) throws Exception {
        if (g() == null) {
            if (this.f41460a) {
                String str2 = f41459d;
                Log.w(str2, "Cannot send STOMP message: " + str);
            }
            return null;
        }
        if (this.f41460a) {
            String str3 = f41459d;
            Log.d(str3, "Send STOMP message: " + str);
        }
        k(str);
        return null;
    }

    @NonNull
    public j<a> a() {
        return this.f41461b;
    }

    @NonNull
    public j<String> b() {
        return this.f41462c.s(h().p());
    }

    /* access modifiers changed from: protected */
    public abstract void d();

    public rj.b disconnect() {
        return rj.b.f(new b(this));
    }

    /* access modifiers changed from: protected */
    public void e(@NonNull a aVar) {
        if (this.f41460a) {
            String str = f41459d;
            Log.d(str, "Emit lifecycle event: " + aVar.b().name());
        }
        this.f41461b.onNext(aVar);
    }

    /* access modifiers changed from: protected */
    public void f(String str) {
        if (this.f41460a) {
            String str2 = f41459d;
            Log.d(str2, "Receive STOMP message: " + str);
        }
        this.f41462c.onNext(str);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public abstract Object g();

    /* access modifiers changed from: protected */
    public abstract void j();

    /* access modifiers changed from: protected */
    public abstract void k(String str);

    public void l(boolean z10) {
        this.f41460a = z10;
    }

    @NonNull
    public rj.b send(String str) {
        return rj.b.g(new c(this, str));
    }
}
