package androidx.work;

import android.os.Build;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\t\b&\u0018\u0000 \n2\u00020\u0001:\u0002\u0003\bB'\b\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u0017\u0010\f\u001a\u00020\u00078\u0007¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b\b\u0010\u0013¨\u0006\u0017"}, d2 = {"Landroidx/work/a0;", "", "Ljava/util/UUID;", "a", "Ljava/util/UUID;", "()Ljava/util/UUID;", "id", "Landroidx/work/impl/model/a;", "b", "Landroidx/work/impl/model/a;", "d", "()Landroidx/work/impl/model/a;", "workSpec", "", "", "c", "Ljava/util/Set;", "()Ljava/util/Set;", "tags", "()Ljava/lang/String;", "stringId", "<init>", "(Ljava/util/UUID;Landroidx/work/impl/model/a;Ljava/util/Set;)V", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
public abstract class a0 {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final b f7338d = new b((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final UUID f7339a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final androidx.work.impl.model.a f7340b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Set<String> f7341c;

    @Metadata(bv = {}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\b\n\b&\u0018\u0000*\u0012\b\u0000\u0010\u0001*\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u0000*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004B\u0019\b\u0000\u0012\u000e\u0010(\u001a\n\u0012\u0006\b\u0001\u0012\u00020$0#¢\u0006\u0004\bD\u0010EJ\u0015\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000f\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00028\u00002\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00028\u0001¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00028\u0001H ¢\u0006\u0004\b\"\u0010!R\"\u0010(\u001a\n\u0012\u0006\b\u0001\u0012\u00020$0#8\u0000X\u0004¢\u0006\f\n\u0004\b\u001b\u0010%\u001a\u0004\b&\u0010'R\"\u0010/\u001a\u00020)8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b \u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u0010\u0006\u001a\u00020\u00058\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\"\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u0010;\u001a\u0002058\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b+\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R \u0010@\u001a\b\u0012\u0004\u0012\u00020\u00190<8\u0000X\u0004¢\u0006\f\n\u0004\b1\u0010=\u001a\u0004\b>\u0010?R\u0014\u0010C\u001a\u00028\u00008 X \u0004¢\u0006\u0006\u001a\u0004\bA\u0010B¨\u0006F"}, d2 = {"Landroidx/work/a0$a;", "B", "Landroidx/work/a0;", "W", "", "Ljava/util/UUID;", "id", "k", "(Ljava/util/UUID;)Landroidx/work/a0$a;", "Landroidx/work/a;", "backoffPolicy", "", "backoffDelay", "Ljava/util/concurrent/TimeUnit;", "timeUnit", "i", "(Landroidx/work/a;JLjava/util/concurrent/TimeUnit;)Landroidx/work/a0$a;", "Landroidx/work/c;", "constraints", "j", "(Landroidx/work/c;)Landroidx/work/a0$a;", "Landroidx/work/e;", "inputData", "m", "(Landroidx/work/e;)Landroidx/work/a0$a;", "", "tag", "a", "(Ljava/lang/String;)Landroidx/work/a0$a;", "duration", "l", "(JLjava/util/concurrent/TimeUnit;)Landroidx/work/a0$a;", "b", "()Landroidx/work/a0;", "c", "Ljava/lang/Class;", "Landroidx/work/o;", "Ljava/lang/Class;", "getWorkerClass$work_runtime_release", "()Ljava/lang/Class;", "workerClass", "", "Z", "d", "()Z", "setBackoffCriteriaSet$work_runtime_release", "(Z)V", "backoffCriteriaSet", "Ljava/util/UUID;", "e", "()Ljava/util/UUID;", "setId$work_runtime_release", "(Ljava/util/UUID;)V", "Landroidx/work/impl/model/a;", "Landroidx/work/impl/model/a;", "h", "()Landroidx/work/impl/model/a;", "setWorkSpec$work_runtime_release", "(Landroidx/work/impl/model/a;)V", "workSpec", "", "Ljava/util/Set;", "f", "()Ljava/util/Set;", "tags", "g", "()Landroidx/work/a0$a;", "thisObject", "<init>", "(Ljava/lang/Class;)V", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static abstract class a<B extends a<B, ?>, W extends a0> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Class<? extends o> f7342a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f7343b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private UUID f7344c = UUID.randomUUID();
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private androidx.work.impl.model.a f7345d;
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        private final Set<String> f7346e;

        public a(@NotNull Class<? extends o> cls) {
            this.f7342a = cls;
            this.f7345d = new androidx.work.impl.model.a(this.f7344c.toString(), cls.getName());
            this.f7346e = t0.g(cls.getName());
        }

        @NotNull
        public final B a(@NotNull String str) {
            this.f7346e.add(str);
            return g();
        }

        @NotNull
        public final W b() {
            boolean z10;
            W c10 = c();
            c cVar = this.f7345d.f7618j;
            int i10 = Build.VERSION.SDK_INT;
            boolean z11 = false;
            if ((i10 < 24 || !cVar.e()) && !cVar.f() && !cVar.g() && (i10 < 23 || !cVar.h())) {
                z10 = false;
            } else {
                z10 = true;
            }
            androidx.work.impl.model.a aVar = this.f7345d;
            if (aVar.f7625q) {
                if (!z10) {
                    if (aVar.f7615g <= 0) {
                        z11 = true;
                    }
                    if (!z11) {
                        throw new IllegalArgumentException("Expedited jobs cannot be delayed".toString());
                    }
                } else {
                    throw new IllegalArgumentException("Expedited jobs only support network and storage constraints".toString());
                }
            }
            k(UUID.randomUUID());
            return c10;
        }

        @NotNull
        public abstract W c();

        public final boolean d() {
            return this.f7343b;
        }

        @NotNull
        public final UUID e() {
            return this.f7344c;
        }

        @NotNull
        public final Set<String> f() {
            return this.f7346e;
        }

        @NotNull
        public abstract B g();

        @NotNull
        public final androidx.work.impl.model.a h() {
            return this.f7345d;
        }

        @NotNull
        public final B i(@NotNull a aVar, long j10, @NotNull TimeUnit timeUnit) {
            this.f7343b = true;
            androidx.work.impl.model.a aVar2 = this.f7345d;
            aVar2.f7620l = aVar;
            aVar2.k(timeUnit.toMillis(j10));
            return g();
        }

        @NotNull
        public final B j(@NotNull c cVar) {
            this.f7345d.f7618j = cVar;
            return g();
        }

        @NotNull
        public final B k(@NotNull UUID uuid) {
            this.f7344c = uuid;
            this.f7345d = new androidx.work.impl.model.a(uuid.toString(), this.f7345d);
            return g();
        }

        @NotNull
        public B l(long j10, @NotNull TimeUnit timeUnit) {
            boolean z10;
            this.f7345d.f7615g = timeUnit.toMillis(j10);
            if (Long.MAX_VALUE - System.currentTimeMillis() > this.f7345d.f7615g) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return g();
            }
            throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!".toString());
        }

        @NotNull
        public final B m(@NotNull e eVar) {
            this.f7345d.f7613e = eVar;
            return g();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\t"}, d2 = {"Landroidx/work/a0$b;", "", "", "DEFAULT_BACKOFF_DELAY_MILLIS", "J", "MAX_BACKOFF_MILLIS", "MIN_BACKOFF_MILLIS", "<init>", "()V", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public a0(@NotNull UUID uuid, @NotNull androidx.work.impl.model.a aVar, @NotNull Set<String> set) {
        this.f7339a = uuid;
        this.f7340b = aVar;
        this.f7341c = set;
    }

    @NotNull
    public UUID a() {
        return this.f7339a;
    }

    @NotNull
    public final String b() {
        return a().toString();
    }

    @NotNull
    public final Set<String> c() {
        return this.f7341c;
    }

    @NotNull
    public final androidx.work.impl.model.a d() {
        return this.f7340b;
    }
}
