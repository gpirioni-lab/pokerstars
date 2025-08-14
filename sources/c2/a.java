package c2;

import a2.d;
import a2.f;
import android.content.Context;
import b2.b;
import fl.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import ln.c1;
import ln.m0;
import ln.n0;
import ln.v2;
import ln.y1;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a^\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\r0\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022 \b\u0002\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b0\u00070\u00052\b\b\u0002\u0010\u000b\u001a\u00020\n¨\u0006\u000f"}, d2 = {"", "name", "Lb2/b;", "Ld2/d;", "corruptionHandler", "Lkotlin/Function1;", "Landroid/content/Context;", "", "La2/d;", "produceMigrations", "Lln/m0;", "scope", "Lfl/c;", "La2/f;", "a", "datastore-preferences_release"}, k = 2, mv = {1, 5, 1})
public final class a {

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n"}, d2 = {"Landroid/content/Context;", "it", "", "La2/d;", "Ld2/d;", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    /* renamed from: c2.a$a  reason: collision with other inner class name */
    static final class C0122a extends t implements Function1<Context, List<? extends d<d2.d>>> {

        /* renamed from: l  reason: collision with root package name */
        public static final C0122a f8483l = new C0122a();

        C0122a() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final List<d<d2.d>> invoke(@NotNull Context context) {
            return r.j();
        }
    }

    @NotNull
    public static final c<Context, f<d2.d>> a(@NotNull String str, b<d2.d> bVar, @NotNull Function1<? super Context, ? extends List<? extends d<d2.d>>> function1, @NotNull m0 m0Var) {
        return new c(str, bVar, function1, m0Var);
    }

    public static /* synthetic */ c b(String str, b bVar, Function1 function1, m0 m0Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bVar = null;
        }
        if ((i10 & 4) != 0) {
            function1 = C0122a.f8483l;
        }
        if ((i10 & 8) != 0) {
            m0Var = n0.a(c1.b().plus(v2.b((y1) null, 1, (Object) null)));
        }
        return a(str, bVar, function1, m0Var);
    }
}
