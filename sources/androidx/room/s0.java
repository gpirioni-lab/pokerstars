package androidx.room;

import c3.n;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;

@Metadata(bv = {}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0007H$J\b\u0010\n\u001a\u00020\tH\u0014J\b\u0010\u000b\u001a\u00020\u0002H\u0016J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0002H\u0016R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0017\u001a\u00020\u00028BX\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0006\u0010\u0016¨\u0006\u001a"}, d2 = {"Landroidx/room/s0;", "", "Lc3/n;", "createNewStatement", "", "canUseCached", "getStmt", "", "createQuery", "", "assertNotMainThread", "acquire", "statement", "release", "Landroidx/room/m0;", "database", "Landroidx/room/m0;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "lock", "Ljava/util/concurrent/atomic/AtomicBoolean;", "stmt$delegate", "Lsk/m;", "()Lc3/n;", "stmt", "<init>", "(Landroidx/room/m0;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
public abstract class s0 {
    @NotNull
    private final m0 database;
    @NotNull
    private final AtomicBoolean lock = new AtomicBoolean(false);
    @NotNull
    private final m stmt$delegate = o.a(new a(this));

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lc3/n;", "b", "()Lc3/n;"}, k = 3, mv = {1, 7, 1})
    static final class a extends t implements Function0<n> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ s0 f6741l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(s0 s0Var) {
            super(0);
            this.f6741l = s0Var;
        }

        @NotNull
        /* renamed from: b */
        public final n invoke() {
            return this.f6741l.createNewStatement();
        }
    }

    public s0(@NotNull m0 m0Var) {
        this.database = m0Var;
    }

    /* access modifiers changed from: private */
    public final n createNewStatement() {
        return this.database.compileStatement(createQuery());
    }

    private final n getStmt() {
        return (n) this.stmt$delegate.getValue();
    }

    @NotNull
    public n acquire() {
        assertNotMainThread();
        return getStmt(this.lock.compareAndSet(false, true));
    }

    /* access modifiers changed from: protected */
    public void assertNotMainThread() {
        this.database.assertNotMainThread();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract String createQuery();

    public void release(@NotNull n nVar) {
        if (nVar == getStmt()) {
            this.lock.set(false);
        }
    }

    private final n getStmt(boolean z10) {
        if (z10) {
            return getStmt();
        }
        return createNewStatement();
    }
}
