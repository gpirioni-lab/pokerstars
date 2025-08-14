package bb;

import b7.q;
import gb.o3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lb.r;
import mb.i;
import org.jetbrains.annotations.NotNull;
import sa.j0;
import x8.g;

@Metadata(bv = {}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\bR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0013"}, d2 = {"Lbb/h0;", "Lx8/g;", "Lb7/q$a;", "data", "", "c", "a", "Llb/r;", "Llb/r;", "request", "Lsa/j0;", "b", "Lsa/j0;", "controller", "", "Ljava/lang/String;", "requestedDialogId", "<init>", "(Llb/r;Lsa/j0;Ljava/lang/String;)V", "messaging_release"}, k = 1, mv = {1, 6, 0})
final class h0 implements g<q.a> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final r f20464a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final j0 f20465b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f20466c;

    public h0(@NotNull r rVar, @NotNull j0 j0Var, @NotNull String str) {
        this.f20464a = rVar;
        this.f20465b = j0Var;
        this.f20466c = str;
    }

    /* access modifiers changed from: private */
    public static final void d(h0 h0Var) {
        String str;
        o3 u10 = h0Var.f20465b.f28014e.u();
        if (u10 != null) {
            str = u10.g();
        } else {
            str = null;
        }
        if (Intrinsics.a(str, h0Var.f20466c)) {
            i P = h0Var.f20465b.P();
            P.g(true);
            P.B(u10);
        }
    }

    public void a() {
        this.f20464a.j(this);
    }

    /* renamed from: c */
    public void onSuccess(q.a aVar) {
        o7.g.b(new g0(this));
        this.f20464a.j(this);
    }
}
