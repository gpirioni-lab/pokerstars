package androidx.room;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.util.Pair;
import androidx.annotation.RequiresApi;
import androidx.room.m0;
import c3.j;
import c3.m;
import c3.n;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010'\u001a\u00020\u0001\u0012\u0006\u0010+\u001a\u00020(\u0012\u0006\u0010/\u001a\u00020,¢\u0006\u0004\b<\u0010=J\t\u0010\u0003\u001a\u00020\u0002H\u0001J\t\u0010\u0005\u001a\u00020\u0004H\u0001JF\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u00062\u0012\u0010\u000f\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000e\u0018\u00010\rH\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0006H\u0016J\b\u0010\u0015\u001a\u00020\u0002H\u0016J\b\u0010\u0016\u001a\u00020\u0002H\u0016J\b\u0010\u0017\u001a\u00020\u0002H\u0016J\b\u0010\u0018\u001a\u00020\u0002H\u0016J\u0010\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0006H\u0016J\u0010\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001cH\u0016J\u001a\u0010 \u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016J\u0010\u0010!\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0006H\u0016J)\u0010#\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00062\u0010\u0010\"\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000e0\rH\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8\u0002X\u0004¢\u0006\u0006\n\u0004\b-\u0010.R(\u00104\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000601\u0018\u0001008VX\u0005¢\u0006\u0006\u001a\u0004\b2\u00103R\u0014\u00105\u001a\u00020\u00048\u0016X\u0005¢\u0006\u0006\u001a\u0004\b5\u00106R\u0014\u00108\u001a\u00020\u00048WX\u0005¢\u0006\u0006\u001a\u0004\b7\u00106R\u0016\u0010;\u001a\u0004\u0018\u00010\u00068\u0016X\u0005¢\u0006\u0006\u001a\u0004\b9\u0010:¨\u0006>"}, d2 = {"Landroidx/room/e0;", "Lc3/j;", "", "close", "", "K0", "", "table", "", "conflictAlgorithm", "Landroid/content/ContentValues;", "values", "whereClause", "", "", "whereArgs", "x0", "(Ljava/lang/String;ILandroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/Object;)I", "sql", "Lc3/n;", "p0", "l", "J", "Q", "H", "query", "Landroid/database/Cursor;", "B0", "Lc3/m;", "k", "Landroid/os/CancellationSignal;", "cancellationSignal", "S0", "q", "bindArgs", "I", "(Ljava/lang/String;[Ljava/lang/Object;)V", "a", "Lc3/j;", "delegate", "Ljava/util/concurrent/Executor;", "b", "Ljava/util/concurrent/Executor;", "queryCallbackExecutor", "Landroidx/room/m0$g;", "c", "Landroidx/room/m0$g;", "queryCallback", "", "Landroid/util/Pair;", "n", "()Ljava/util/List;", "attachedDbs", "isOpen", "()Z", "P0", "isWriteAheadLoggingEnabled", "getPath", "()Ljava/lang/String;", "path", "<init>", "(Lc3/j;Ljava/util/concurrent/Executor;Landroidx/room/m0$g;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class e0 implements j {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final j f6603a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Executor f6604b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final m0.g f6605c;

    public e0(@NotNull j jVar, @NotNull Executor executor, @NotNull m0.g gVar) {
        this.f6603a = jVar;
        this.f6604b = executor;
        this.f6605c = gVar;
    }

    /* access modifiers changed from: private */
    public static final void E(e0 e0Var) {
        e0Var.f6605c.a("BEGIN EXCLUSIVE TRANSACTION", r.j());
    }

    /* access modifiers changed from: private */
    public static final void L(e0 e0Var) {
        e0Var.f6605c.a("BEGIN DEFERRED TRANSACTION", r.j());
    }

    /* access modifiers changed from: private */
    public static final void V(e0 e0Var) {
        e0Var.f6605c.a("END TRANSACTION", r.j());
    }

    /* access modifiers changed from: private */
    public static final void W(e0 e0Var, String str) {
        e0Var.f6605c.a(str, r.j());
    }

    /* access modifiers changed from: private */
    public static final void X(e0 e0Var, String str, List list) {
        e0Var.f6605c.a(str, list);
    }

    /* access modifiers changed from: private */
    public static final void Y(e0 e0Var, String str) {
        e0Var.f6605c.a(str, r.j());
    }

    /* access modifiers changed from: private */
    public static final void a0(e0 e0Var, m mVar, h0 h0Var) {
        e0Var.f6605c.a(mVar.b(), h0Var.a());
    }

    /* access modifiers changed from: private */
    public static final void b0(e0 e0Var, m mVar, h0 h0Var) {
        e0Var.f6605c.a(mVar.b(), h0Var.a());
    }

    /* access modifiers changed from: private */
    public static final void c0(e0 e0Var) {
        e0Var.f6605c.a("TRANSACTION SUCCESSFUL", r.j());
    }

    @NotNull
    public Cursor B0(@NotNull String str) {
        this.f6604b.execute(new a0(this, str));
        return this.f6603a.B0(str);
    }

    public void H() {
        this.f6604b.execute(new x(this));
        this.f6603a.H();
    }

    public void I(@NotNull String str, @NotNull Object[] objArr) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(q.e(objArr));
        this.f6604b.execute(new d0(this, str, arrayList));
        this.f6603a.I(str, new List[]{arrayList});
    }

    public void J() {
        this.f6604b.execute(new v(this));
        this.f6603a.J();
    }

    public boolean K0() {
        return this.f6603a.K0();
    }

    @RequiresApi
    public boolean P0() {
        return this.f6603a.P0();
    }

    public void Q() {
        this.f6604b.execute(new b0(this));
        this.f6603a.Q();
    }

    @NotNull
    public Cursor S0(@NotNull m mVar, CancellationSignal cancellationSignal) {
        h0 h0Var = new h0();
        mVar.a(h0Var);
        this.f6604b.execute(new w(this, mVar, h0Var));
        return this.f6603a.k(mVar);
    }

    public void close() {
        this.f6603a.close();
    }

    public String getPath() {
        return this.f6603a.getPath();
    }

    public boolean isOpen() {
        return this.f6603a.isOpen();
    }

    @NotNull
    public Cursor k(@NotNull m mVar) {
        h0 h0Var = new h0();
        mVar.a(h0Var);
        this.f6604b.execute(new y(this, mVar, h0Var));
        return this.f6603a.k(mVar);
    }

    public void l() {
        this.f6604b.execute(new z(this));
        this.f6603a.l();
    }

    public List<Pair<String, String>> n() {
        return this.f6603a.n();
    }

    @NotNull
    public n p0(@NotNull String str) {
        return new k0(this.f6603a.p0(str), str, this.f6604b, this.f6605c);
    }

    public void q(@NotNull String str) {
        this.f6604b.execute(new c0(this, str));
        this.f6603a.q(str);
    }

    public int x0(@NotNull String str, int i10, @NotNull ContentValues contentValues, String str2, Object[] objArr) {
        return this.f6603a.x0(str, i10, contentValues, str2, objArr);
    }
}
