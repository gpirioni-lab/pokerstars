package ln;

import org.jetbrains.annotations.NotNull;
import qn.h0;

public final class h2 {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final h0 f43776a = new h0("COMPLETING_ALREADY");
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final h0 f43777b = new h0("COMPLETING_WAITING_CHILDREN");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final h0 f43778c = new h0("COMPLETING_RETRY");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final h0 f43779d = new h0("TOO_LATE_TO_CANCEL");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final h0 f43780e = new h0("SEALED");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final h1 f43781f = new h1(false);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final h1 f43782g = new h1(true);

    public static final Object g(Object obj) {
        return obj instanceof t1 ? new u1((t1) obj) : obj;
    }

    public static final Object h(Object obj) {
        t1 t1Var;
        u1 u1Var = obj instanceof u1 ? (u1) obj : null;
        return (u1Var == null || (t1Var = u1Var.f43834a) == null) ? obj : t1Var;
    }
}
