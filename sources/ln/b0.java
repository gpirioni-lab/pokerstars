package ln;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

final class b0 {

    /* renamed from: a  reason: collision with root package name */
    public final Object f43717a;

    /* renamed from: b  reason: collision with root package name */
    public final m f43718b;

    /* renamed from: c  reason: collision with root package name */
    public final Function1<Throwable, Unit> f43719c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f43720d;

    /* renamed from: e  reason: collision with root package name */
    public final Throwable f43721e;

    public b0(Object obj, m mVar, Function1<? super Throwable, Unit> function1, Object obj2, Throwable th2) {
        this.f43717a = obj;
        this.f43718b = mVar;
        this.f43719c = function1;
        this.f43720d = obj2;
        this.f43721e = th2;
    }

    public static /* synthetic */ b0 b(b0 b0Var, Object obj, m mVar, Function1<Throwable, Unit> function1, Object obj2, Throwable th2, int i10, Object obj3) {
        if ((i10 & 1) != 0) {
            obj = b0Var.f43717a;
        }
        if ((i10 & 2) != 0) {
            mVar = b0Var.f43718b;
        }
        m mVar2 = mVar;
        if ((i10 & 4) != 0) {
            function1 = b0Var.f43719c;
        }
        Function1<Throwable, Unit> function12 = function1;
        if ((i10 & 8) != 0) {
            obj2 = b0Var.f43720d;
        }
        Object obj4 = obj2;
        if ((i10 & 16) != 0) {
            th2 = b0Var.f43721e;
        }
        return b0Var.a(obj, mVar2, function12, obj4, th2);
    }

    @NotNull
    public final b0 a(Object obj, m mVar, Function1<? super Throwable, Unit> function1, Object obj2, Throwable th2) {
        return new b0(obj, mVar, function1, obj2, th2);
    }

    public final boolean c() {
        return this.f43721e != null;
    }

    public final void d(@NotNull p<?> pVar, @NotNull Throwable th2) {
        m mVar = this.f43718b;
        if (mVar != null) {
            pVar.n(mVar, th2);
        }
        Function1<Throwable, Unit> function1 = this.f43719c;
        if (function1 != null) {
            pVar.p(function1, th2);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return Intrinsics.a(this.f43717a, b0Var.f43717a) && Intrinsics.a(this.f43718b, b0Var.f43718b) && Intrinsics.a(this.f43719c, b0Var.f43719c) && Intrinsics.a(this.f43720d, b0Var.f43720d) && Intrinsics.a(this.f43721e, b0Var.f43721e);
    }

    public int hashCode() {
        Object obj = this.f43717a;
        int i10 = 0;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        m mVar = this.f43718b;
        int hashCode2 = (hashCode + (mVar == null ? 0 : mVar.hashCode())) * 31;
        Function1<Throwable, Unit> function1 = this.f43719c;
        int hashCode3 = (hashCode2 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Object obj2 = this.f43720d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th2 = this.f43721e;
        if (th2 != null) {
            i10 = th2.hashCode();
        }
        return hashCode4 + i10;
    }

    @NotNull
    public String toString() {
        return "CompletedContinuation(result=" + this.f43717a + ", cancelHandler=" + this.f43718b + ", onCancellation=" + this.f43719c + ", idempotentResume=" + this.f43720d + ", cancelCause=" + this.f43721e + ')';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b0(Object obj, m mVar, Function1 function1, Object obj2, Throwable th2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i10 & 2) != 0 ? null : mVar, (i10 & 4) != 0 ? null : function1, (i10 & 8) != 0 ? null : obj2, (i10 & 16) != 0 ? null : th2);
    }
}
