package androidx.room;

import androidx.room.m0;
import c3.n;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0017\u001a\u00020\u0001\u0012\u0006\u0010\u001a\u001a\u00020\u0011\u0012\u0006\u0010\u001e\u001a\u00020\u001b\u0012\u0006\u0010\"\u001a\u00020\u001f¢\u0006\u0004\b'\u0010(J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\t\u0010\b\u001a\u00020\u0006H\u0001J\b\u0010\t\u001a\u00020\u0002H\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0002H\u0016J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\nH\u0016J\u0018\u0010\u0010\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u000fH\u0016J\u0018\u0010\u0012\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0011H\u0016J\u0018\u0010\u0014\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0013H\u0016R\u0014\u0010\u0017\u001a\u00020\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001c\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040#8\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006)"}, d2 = {"Landroidx/room/k0;", "Lc3/n;", "", "bindIndex", "", "value", "", "m", "close", "v", "", "l0", "index", "H0", "w0", "", "x", "", "o0", "", "y0", "a", "Lc3/n;", "delegate", "b", "Ljava/lang/String;", "sqlStatement", "Ljava/util/concurrent/Executor;", "c", "Ljava/util/concurrent/Executor;", "queryCallbackExecutor", "Landroidx/room/m0$g;", "d", "Landroidx/room/m0$g;", "queryCallback", "", "e", "Ljava/util/List;", "bindArgsCache", "<init>", "(Lc3/n;Ljava/lang/String;Ljava/util/concurrent/Executor;Landroidx/room/m0$g;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class k0 implements n {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final n f6642a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f6643b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Executor f6644c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final m0.g f6645d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final List<Object> f6646e = new ArrayList();

    public k0(@NotNull n nVar, @NotNull String str, @NotNull Executor executor, @NotNull m0.g gVar) {
        this.f6642a = nVar;
        this.f6643b = str;
        this.f6644c = executor;
        this.f6645d = gVar;
    }

    /* access modifiers changed from: private */
    public static final void d(k0 k0Var) {
        k0Var.f6645d.a(k0Var.f6643b, k0Var.f6646e);
    }

    /* access modifiers changed from: private */
    public static final void g(k0 k0Var) {
        k0Var.f6645d.a(k0Var.f6643b, k0Var.f6646e);
    }

    private final void m(int i10, Object obj) {
        int i11 = i10 - 1;
        if (i11 >= this.f6646e.size()) {
            int size = (i11 - this.f6646e.size()) + 1;
            for (int i12 = 0; i12 < size; i12++) {
                this.f6646e.add((Object) null);
            }
        }
        this.f6646e.set(i11, obj);
    }

    public void H0(int i10) {
        Object[] array = this.f6646e.toArray(new Object[0]);
        m(i10, Arrays.copyOf(array, array.length));
        this.f6642a.H0(i10);
    }

    public void close() {
        this.f6642a.close();
    }

    public long l0() {
        this.f6644c.execute(new j0(this));
        return this.f6642a.l0();
    }

    public void o0(int i10, @NotNull String str) {
        m(i10, str);
        this.f6642a.o0(i10, str);
    }

    public int v() {
        this.f6644c.execute(new i0(this));
        return this.f6642a.v();
    }

    public void w0(int i10, long j10) {
        m(i10, Long.valueOf(j10));
        this.f6642a.w0(i10, j10);
    }

    public void x(int i10, double d10) {
        m(i10, Double.valueOf(d10));
        this.f6642a.x(i10, d10);
    }

    public void y0(int i10, @NotNull byte[] bArr) {
        m(i10, bArr);
        this.f6642a.y0(i10, bArr);
    }
}
