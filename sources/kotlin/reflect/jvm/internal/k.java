package kotlin.reflect.jvm.internal;

import an.f;
import an.j;
import im.n;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import km.e;
import km.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.j;
import lm.a;
import mm.d;
import mm.i;
import org.jetbrains.annotations.NotNull;
import pl.l0;
import pl.m;
import pl.t;
import pl.u0;
import xl.a0;

public abstract class k {

    public static final class a extends k {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Field f43162a;

        public a(@NotNull Field field) {
            super((DefaultConstructorMarker) null);
            this.f43162a = field;
        }

        @NotNull
        public String a() {
            return a0.b(this.f43162a.getName()) + "()" + ul.d.b(this.f43162a.getType());
        }

        @NotNull
        public final Field b() {
            return this.f43162a;
        }
    }

    public static final class b extends k {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Method f43163a;

        /* renamed from: b  reason: collision with root package name */
        private final Method f43164b;

        public b(@NotNull Method method, Method method2) {
            super((DefaultConstructorMarker) null);
            this.f43163a = method;
            this.f43164b = method2;
        }

        @NotNull
        public String a() {
            return d0.b(this.f43163a);
        }

        @NotNull
        public final Method b() {
            return this.f43163a;
        }

        public final Method c() {
            return this.f43164b;
        }
    }

    public static final class c extends k {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final u0 f43165a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final n f43166b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final a.d f43167c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final km.c f43168d;
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        private final g f43169e;
        @NotNull

        /* renamed from: f  reason: collision with root package name */
        private final String f43170f;

        public c(@NotNull u0 u0Var, @NotNull n nVar, @NotNull a.d dVar, @NotNull km.c cVar, @NotNull g gVar) {
            super((DefaultConstructorMarker) null);
            String str;
            this.f43165a = u0Var;
            this.f43166b = nVar;
            this.f43167c = dVar;
            this.f43168d = cVar;
            this.f43169e = gVar;
            if (dVar.B()) {
                str = cVar.getString(dVar.w().s()) + cVar.getString(dVar.w().r());
            } else {
                d.a d10 = i.d(i.f44011a, nVar, cVar, gVar, false, 8, (Object) null);
                if (d10 != null) {
                    String d11 = d10.d();
                    str = a0.b(d11) + c() + "()" + d10.e();
                } else {
                    throw new x("No field signature for property: " + u0Var);
                }
            }
            this.f43170f = str;
        }

        private final String c() {
            String str;
            m b10 = this.f43165a.b();
            if (Intrinsics.a(this.f43165a.getVisibility(), t.f45537d) && (b10 instanceof an.d)) {
                Integer num = (Integer) e.a(((an.d) b10).Y0(), lm.a.f43638i);
                if (num == null || (str = this.f43168d.getString(num.intValue())) == null) {
                    str = "main";
                }
                return '$' + nm.g.b(str);
            } else if (!Intrinsics.a(this.f43165a.getVisibility(), t.f45534a) || !(b10 instanceof l0)) {
                return "";
            } else {
                f H = ((j) this.f43165a).H();
                if (!(H instanceof gm.m)) {
                    return "";
                }
                gm.m mVar = (gm.m) H;
                if (mVar.f() == null) {
                    return "";
                }
                return '$' + mVar.h().c();
            }
        }

        @NotNull
        public String a() {
            return this.f43170f;
        }

        @NotNull
        public final u0 b() {
            return this.f43165a;
        }

        @NotNull
        public final km.c d() {
            return this.f43168d;
        }

        @NotNull
        public final n e() {
            return this.f43166b;
        }

        @NotNull
        public final a.d f() {
            return this.f43167c;
        }

        @NotNull
        public final g g() {
            return this.f43169e;
        }
    }

    public static final class d extends k {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final j.e f43171a;

        /* renamed from: b  reason: collision with root package name */
        private final j.e f43172b;

        public d(@NotNull j.e eVar, j.e eVar2) {
            super((DefaultConstructorMarker) null);
            this.f43171a = eVar;
            this.f43172b = eVar2;
        }

        @NotNull
        public String a() {
            return this.f43171a.a();
        }

        @NotNull
        public final j.e b() {
            return this.f43171a;
        }

        public final j.e c() {
            return this.f43172b;
        }
    }

    private k() {
    }

    public /* synthetic */ k(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public abstract String a();
}
