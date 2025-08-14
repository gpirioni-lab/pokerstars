package bb;

import gb.f;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sa.q0;
import sa.r0;
import sa.z;
import u7.c;

@Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \b2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0001H\u0016¨\u0006\f"}, d2 = {"Lbb/j;", "Lbb/c;", "task", "Lbb/b;", "i", "", "execute", "", "d", "a", "<init>", "()V", "messaging_release"}, k = 1, mv = {1, 6, 0})
public final class j extends c {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f20470d = new a((DefaultConstructorMarker) null);

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lbb/j$a;", "", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "messaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J&\u0010\n\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J0\u0010\r\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0010\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0006\u0010\u0011\u001a\u00020\u000eJ\u001a\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b¨\u0006\u0013"}, d2 = {"bb/j$b", "Lbb/b;", "", "a", "Lsa/r0;", "type", "Lsa/z;", "lpError", "Ljava/lang/Exception;", "exception", "b", "Lp8/c;", "reason", "c", "", "secondaryTask", "d", "f", "e", "messaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class b implements b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f20471a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ j f20472b;

        b(c cVar, j jVar) {
            this.f20471a = cVar;
            this.f20472b = jVar;
        }

        public void a() {
            c cVar = this.f20471a;
            j jVar = this.f20472b;
            synchronized (this) {
                c cVar2 = c.f17176a;
                cVar2.a("ConcurrentTasks", "Finished executing task: " + cVar.d());
                c.f20438c.put(cVar, q0.SUCCESS);
                if (f()) {
                    f.e();
                    b bVar = jVar.f20439b;
                    if (bVar != null) {
                        bVar.a();
                    }
                }
                Unit unit = Unit.f39065a;
            }
        }

        public void b(r0 r0Var, z zVar, Exception exc) {
            b bVar;
            c cVar = c.f17176a;
            cVar.p("ConcurrentTasks", "Failed to execute task: " + this.f20471a.d());
            if (e(zVar, (p8.c) null) && (bVar = this.f20472b.f20439b) != null) {
                bVar.b(r0Var, zVar, exc);
            }
            c.f20438c.put(this.f20471a, q0.FAILURE);
        }

        public void c(r0 r0Var, z zVar, p8.c cVar, Exception exc) {
            b bVar;
            c cVar2 = c.f17176a;
            cVar2.p("ConcurrentTasks", "Failed to execute task: " + this.f20471a.d());
            if (e(zVar, cVar) && (bVar = this.f20472b.f20439b) != null) {
                bVar.c(r0Var, zVar, cVar, exc);
            }
            c.f20438c.put(this.f20471a, q0.FAILURE);
        }

        public void d(boolean z10) {
            b bVar = this.f20472b.f20439b;
            if (bVar != null) {
                bVar.d(z10);
            }
        }

        public final boolean e(z zVar, p8.c cVar) {
            if (!(cVar == p8.a.USER_EXPIRED || cVar == p8.a.TOKEN_EXPIRED || cVar == p8.a.INVALID_CERTIFICATE || zVar == z.INVALID_SDK_VERSION || zVar == z.INVALID_CERTIFICATE)) {
                for (q0 compareTo : c.f20438c.values()) {
                    if (compareTo.compareTo(q0.FAILURE) == 0) {
                        return false;
                    }
                }
            }
            return true;
        }

        public final boolean f() {
            for (q0 compareTo : c.f20438c.values()) {
                if (compareTo.compareTo(q0.SUCCESS) != 0) {
                    return false;
                }
            }
            return true;
        }
    }

    private final b i(c cVar) {
        return new b(cVar, this);
    }

    public void a(@NotNull c cVar) {
        cVar.g(i(cVar));
        c.f20438c.put(cVar, q0.CREATED);
    }

    @NotNull
    public String d() {
        return "ConcurrentTasks";
    }

    public void execute() {
        f.f();
        for (Map.Entry next : c.f20438c.entrySet()) {
            c cVar = (c) next.getKey();
            q0 q0Var = (q0) next.getValue();
            synchronized (this) {
                if (q0Var == q0.CREATED || q0Var == q0.FAILURE) {
                    cVar.f20451a = this.f20451a;
                    c cVar2 = c.f17176a;
                    cVar2.a("ConcurrentTasks", "Executing task: " + cVar.d() + " with state: " + q0Var);
                    c.f20438c.put(cVar, q0.STARTED);
                    cVar.execute();
                }
                Unit unit = Unit.f39065a;
            }
        }
    }
}
