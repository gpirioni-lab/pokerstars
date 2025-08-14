package androidx.lifecycle;

import androidx.lifecycle.m;
import kotlin.jvm.functions.Function0;
import ln.o;
import org.jetbrains.annotations.NotNull;
import sk.t;
import sk.u;

public final class WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 implements s {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ m.b f5901a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ m f5902b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ o<Object> f5903c;

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ Function0<Object> f5904d;

    public void k(@NotNull v vVar, @NotNull m.a aVar) {
        Object obj;
        if (aVar == m.a.Companion.d(this.f5901a)) {
            this.f5902b.d(this);
            o<Object> oVar = this.f5903c;
            Function0<Object> function0 = this.f5904d;
            try {
                t.a aVar2 = t.f39789b;
                obj = t.b(function0.invoke());
            } catch (Throwable th2) {
                t.a aVar3 = t.f39789b;
                obj = t.b(u.a(th2));
            }
            oVar.resumeWith(obj);
        } else if (aVar == m.a.ON_DESTROY) {
            this.f5902b.d(this);
            o<Object> oVar2 = this.f5903c;
            t.a aVar4 = t.f39789b;
            oVar2.resumeWith(t.b(u.a(new q())));
        }
    }
}
