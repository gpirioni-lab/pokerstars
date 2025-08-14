package gn;

import gn.g;
import java.util.Arrays;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.text.Regex;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.y;

public final class h {

    /* renamed from: a  reason: collision with root package name */
    private final f f41730a;

    /* renamed from: b  reason: collision with root package name */
    private final Regex f41731b;

    /* renamed from: c  reason: collision with root package name */
    private final Collection<f> f41732c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Function1<y, String> f41733d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final f[] f41734e;

    static final class a extends t implements Function1 {

        /* renamed from: l  reason: collision with root package name */
        public static final a f41735l = new a();

        a() {
            super(1);
        }

        /* renamed from: a */
        public final Void invoke(@NotNull y yVar) {
            return null;
        }
    }

    static final class b extends t implements Function1 {

        /* renamed from: l  reason: collision with root package name */
        public static final b f41736l = new b();

        b() {
            super(1);
        }

        /* renamed from: a */
        public final Void invoke(@NotNull y yVar) {
            return null;
        }
    }

    static final class c extends t implements Function1 {

        /* renamed from: l  reason: collision with root package name */
        public static final c f41737l = new c();

        c() {
            super(1);
        }

        /* renamed from: a */
        public final Void invoke(@NotNull y yVar) {
            return null;
        }
    }

    private h(f fVar, Regex regex, Collection<f> collection, Function1<? super y, String> function1, f... fVarArr) {
        this.f41730a = fVar;
        this.f41731b = regex;
        this.f41732c = collection;
        this.f41733d = function1;
        this.f41734e = fVarArr;
    }

    @NotNull
    public final g a(@NotNull y yVar) {
        for (f a10 : this.f41734e) {
            String a11 = a10.a(yVar);
            if (a11 != null) {
                return new g.b(a11);
            }
        }
        String invoke = this.f41733d.invoke(yVar);
        if (invoke != null) {
            return new g.b(invoke);
        }
        return g.c.f41729b;
    }

    public final boolean b(@NotNull y yVar) {
        if (this.f41730a != null && !Intrinsics.a(yVar.getName(), this.f41730a)) {
            return false;
        }
        if (this.f41731b != null) {
            if (!this.f41731b.g(yVar.getName().c())) {
                return false;
            }
        }
        Collection<f> collection = this.f41732c;
        if (collection == null || collection.contains(yVar.getName())) {
            return true;
        }
        return false;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(f fVar, f[] fVarArr, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, fVarArr, (Function1<? super y, String>) (i10 & 4) != 0 ? a.f41735l : function1);
    }

    public h(@NotNull f fVar, @NotNull f[] fVarArr, @NotNull Function1<? super y, String> function1) {
        this(fVar, (Regex) null, (Collection<f>) null, function1, (f[]) Arrays.copyOf(fVarArr, fVarArr.length));
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(Regex regex, f[] fVarArr, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(regex, fVarArr, (Function1<? super y, String>) (i10 & 4) != 0 ? b.f41736l : function1);
    }

    public h(@NotNull Regex regex, @NotNull f[] fVarArr, @NotNull Function1<? super y, String> function1) {
        this((f) null, regex, (Collection<f>) null, function1, (f[]) Arrays.copyOf(fVarArr, fVarArr.length));
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(Collection collection, f[] fVarArr, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((Collection<f>) collection, fVarArr, (Function1<? super y, String>) (i10 & 4) != 0 ? c.f41737l : function1);
    }

    public h(@NotNull Collection<f> collection, @NotNull f[] fVarArr, @NotNull Function1<? super y, String> function1) {
        this((f) null, (Regex) null, collection, function1, (f[]) Arrays.copyOf(fVarArr, fVarArr.length));
    }
}
