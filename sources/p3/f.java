package p3;

import androidx.work.impl.constraints.trackers.ConstraintTracker;
import androidx.work.p;
import androidx.work.q;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import o3.b;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000eB\u0015\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\u000f"}, d2 = {"Lp3/f;", "Lp3/c;", "Lo3/b;", "Landroidx/work/impl/model/a;", "workSpec", "", "b", "value", "i", "Landroidx/work/impl/constraints/trackers/ConstraintTracker;", "tracker", "<init>", "(Landroidx/work/impl/constraints/trackers/ConstraintTracker;)V", "f", "a", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class f extends c<b> {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f13530f = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final String f13531g = p.i("NetworkNotRoamingCtrlr");

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lp3/f$a;", "", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public f(@NotNull ConstraintTracker<b> constraintTracker) {
        super(constraintTracker);
    }

    public boolean b(@NotNull androidx.work.impl.model.a aVar) {
        return aVar.f7618j.d() == q.NOT_ROAMING;
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026 A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* renamed from: i */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean c(@org.jetbrains.annotations.NotNull o3.b r6) {
        /*
            r5 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 0
            r2 = 1
            r3 = 24
            if (r0 >= r3) goto L_0x001a
            androidx.work.p r0 = androidx.work.p.e()
            java.lang.String r3 = f13531g
            java.lang.String r4 = "Not-roaming network constraint is not supported before API 24, only checking for connected state."
            r0.a(r3, r4)
            boolean r6 = r6.a()
            if (r6 != 0) goto L_0x0027
            goto L_0x0026
        L_0x001a:
            boolean r0 = r6.a()
            if (r0 == 0) goto L_0x0026
            boolean r6 = r6.c()
            if (r6 != 0) goto L_0x0027
        L_0x0026:
            r1 = 1
        L_0x0027:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p3.f.c(o3.b):boolean");
    }
}
