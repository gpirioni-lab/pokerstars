package d2;

import a2.d;
import a2.f;
import a2.g;
import b2.b;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ln.m0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010JN\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00060\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007¨\u0006\u0011"}, d2 = {"Ld2/c;", "", "Lb2/b;", "Ld2/d;", "corruptionHandler", "", "La2/d;", "migrations", "Lln/m0;", "scope", "Lkotlin/Function0;", "Ljava/io/File;", "produceFile", "La2/f;", "a", "<init>", "()V", "datastore-preferences-core"}, k = 1, mv = {1, 5, 1})
public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final c f10847a = new c();

    @Metadata(bv = {}, d1 = {"\u0000\u0006\n\u0002\u0018\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\n"}, d2 = {"Ljava/io/File;", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    static final class a extends t implements Function0<File> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Function0<File> f10848l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(Function0<? extends File> function0) {
            super(0);
            this.f10848l = function0;
        }

        @NotNull
        /* renamed from: b */
        public final File invoke() {
            File invoke = this.f10848l.invoke();
            String i10 = k.i(invoke);
            h hVar = h.f10855a;
            if (Intrinsics.a(i10, hVar.e())) {
                return invoke;
            }
            throw new IllegalStateException(("File extension for file: " + invoke + " does not match required extension for Preferences file: " + hVar.e()).toString());
        }
    }

    private c() {
    }

    @NotNull
    public final f<d> a(b<d> bVar, @NotNull List<? extends d<d>> list, @NotNull m0 m0Var, @NotNull Function0<? extends File> function0) {
        return new b(g.f148a.a(h.f10855a, bVar, list, m0Var, new a(function0)));
    }
}
