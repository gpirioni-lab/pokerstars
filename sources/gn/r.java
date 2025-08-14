package gn;

import gn.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.types.g0;
import ml.h;
import org.jetbrains.annotations.NotNull;
import pl.y;

public abstract class r implements f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f41782a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Function1<h, g0> f41783b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f41784c;

    public static final class a extends r {
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        public static final a f41785d = new a();

        /* renamed from: gn.r$a$a  reason: collision with other inner class name */
        static final class C0756a extends t implements Function1<h, g0> {

            /* renamed from: l  reason: collision with root package name */
            public static final C0756a f41786l = new C0756a();

            C0756a() {
                super(1);
            }

            @NotNull
            /* renamed from: a */
            public final g0 invoke(@NotNull h hVar) {
                return hVar.n();
            }
        }

        private a() {
            super("Boolean", C0756a.f41786l, (DefaultConstructorMarker) null);
        }
    }

    public static final class b extends r {
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        public static final b f41787d = new b();

        static final class a extends t implements Function1<h, g0> {

            /* renamed from: l  reason: collision with root package name */
            public static final a f41788l = new a();

            a() {
                super(1);
            }

            @NotNull
            /* renamed from: a */
            public final g0 invoke(@NotNull h hVar) {
                return hVar.D();
            }
        }

        private b() {
            super("Int", a.f41788l, (DefaultConstructorMarker) null);
        }
    }

    public static final class c extends r {
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        public static final c f41789d = new c();

        static final class a extends t implements Function1<h, g0> {

            /* renamed from: l  reason: collision with root package name */
            public static final a f41790l = new a();

            a() {
                super(1);
            }

            @NotNull
            /* renamed from: a */
            public final g0 invoke(@NotNull h hVar) {
                return hVar.Z();
            }
        }

        private c() {
            super("Unit", a.f41790l, (DefaultConstructorMarker) null);
        }
    }

    private r(String str, Function1<? super h, ? extends g0> function1) {
        this.f41782a = str;
        this.f41783b = function1;
        this.f41784c = "must return " + str;
    }

    public /* synthetic */ r(String str, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, function1);
    }

    public String a(@NotNull y yVar) {
        return f.a.a(this, yVar);
    }

    public boolean b(@NotNull y yVar) {
        return Intrinsics.a(yVar.getReturnType(), this.f41783b.invoke(tm.c.j(yVar)));
    }

    @NotNull
    public String getDescription() {
        return this.f41784c;
    }
}
