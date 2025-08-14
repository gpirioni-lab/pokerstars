package androidx.work.impl;

import android.content.Context;
import androidx.room.l0;
import androidx.room.m0;
import androidx.sqlite.db.framework.e;
import c3.k;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import r3.b;
import r3.i;
import r3.n;
import r3.q;
import r3.t;
import r3.w;

@Metadata(bv = {}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \u00052\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0005\u001a\u00020\u0004H&J\b\u0010\u0007\u001a\u00020\u0006H&J\b\u0010\t\u001a\u00020\bH&J\b\u0010\u000b\u001a\u00020\nH&J\b\u0010\r\u001a\u00020\fH&J\b\u0010\u000f\u001a\u00020\u000eH&¨\u0006\u0013"}, d2 = {"Landroidx/work/impl/WorkDatabase;", "Landroidx/room/m0;", "Lr3/t;", "i", "Lr3/b;", "d", "Lr3/w;", "j", "Lr3/i;", "f", "Lr3/n;", "g", "Lr3/q;", "h", "Lr3/e;", "e", "<init>", "()V", "a", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
public abstract class WorkDatabase extends m0 {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f7404d = new a((DefaultConstructorMarker) null);

    @Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¨\u0006\f"}, d2 = {"Landroidx/work/impl/WorkDatabase$a;", "", "Landroid/content/Context;", "context", "Ljava/util/concurrent/Executor;", "queryExecutor", "", "useTestDatabase", "Landroidx/work/impl/WorkDatabase;", "b", "<init>", "()V", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public static final k c(Context context, k.b bVar) {
            k.b.a a10 = k.b.f8504f.a(context);
            a10.d(bVar.f8506b).c(bVar.f8507c).e(true).a(true);
            return new e().create(a10.b());
        }

        @NotNull
        public final WorkDatabase b(@NotNull Context context, @NotNull Executor executor, boolean z10) {
            m0.a<WorkDatabase> aVar;
            Class<WorkDatabase> cls = WorkDatabase.class;
            if (z10) {
                aVar = l0.c(context, cls).c();
            } else {
                aVar = l0.a(context, cls, "androidx.work.workdb").g(new y(context));
            }
            return aVar.h(executor).a(c.f7483a).b(i.f7573a).b(new s(context, 2, 3)).b(j.f7574a).b(k.f7575a).b(new s(context, 5, 6)).b(l.f7576a).b(m.f7577a).b(n.f7638a).b(new f0(context)).b(new s(context, 10, 11)).b(f.f7506a).b(g.f7536a).b(h.f7539a).e().d();
        }
    }

    @NotNull
    public static final WorkDatabase a(@NotNull Context context, @NotNull Executor executor, boolean z10) {
        return f7404d.b(context, executor, z10);
    }

    @NotNull
    public abstract b d();

    @NotNull
    public abstract r3.e e();

    @NotNull
    public abstract i f();

    @NotNull
    public abstract n g();

    @NotNull
    public abstract q h();

    @NotNull
    public abstract t i();

    @NotNull
    public abstract w j();
}
