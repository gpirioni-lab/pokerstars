package xl;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.o;
import kotlin.reflect.f;
import nm.c;
import org.jetbrains.annotations.NotNull;
import sk.k;

public final class x {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final b f46873d = new b((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final x f46874e = new x(v.b((k) null, 1, (Object) null), a.f46878a);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final z f46875a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Function1<c, g0> f46876b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f46877c;

    /* synthetic */ class a extends o implements Function1<c, g0> {

        /* renamed from: a  reason: collision with root package name */
        public static final a f46878a = new a();

        a() {
            super(1);
        }

        @NotNull
        public final String getName() {
            return "getDefaultReportLevelForAnnotation";
        }

        @NotNull
        public final f getOwner() {
            return n0.d(v.class, "compiler.common.jvm");
        }

        @NotNull
        public final String getSignature() {
            return "getDefaultReportLevelForAnnotation(Lorg/jetbrains/kotlin/name/FqName;)Lorg/jetbrains/kotlin/load/java/ReportLevel;";
        }

        @NotNull
        /* renamed from: j */
        public final g0 invoke(@NotNull c cVar) {
            return v.d(cVar);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final x a() {
            return x.f46874e;
        }
    }

    public x(@NotNull z zVar, @NotNull Function1<? super c, ? extends g0> function1) {
        boolean z10;
        this.f46875a = zVar;
        this.f46876b = function1;
        if (zVar.d() || function1.invoke(v.e()) == g0.IGNORE) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f46877c = z10;
    }

    public final boolean b() {
        return this.f46877c;
    }

    @NotNull
    public final Function1<c, g0> c() {
        return this.f46876b;
    }

    @NotNull
    public final z d() {
        return this.f46875a;
    }

    @NotNull
    public String toString() {
        return "JavaTypeEnhancementState(jsr305=" + this.f46875a + ", getReportLevelForAnnotation=" + this.f46876b + ')';
    }
}
