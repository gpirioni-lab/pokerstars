package c2;

import a2.f;
import android.content.Context;
import b2.b;
import d2.d;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import kotlin.reflect.l;
import ln.m0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001BI\b\u0000\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001d\u0012\u001e\u0010\u0012\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000f0\u000e0\r\u0012\u0006\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u001f\u0010 J#\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00022\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0002R\u0014\u0010\f\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR,\u0010\u0012\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000f0\u000e0\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0018R\u001e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006!"}, d2 = {"Lc2/c;", "Lfl/c;", "Landroid/content/Context;", "La2/f;", "Ld2/d;", "thisRef", "Lkotlin/reflect/l;", "property", "d", "", "a", "Ljava/lang/String;", "name", "Lkotlin/Function1;", "", "La2/d;", "b", "Lkotlin/jvm/functions/Function1;", "produceMigrations", "Lln/m0;", "c", "Lln/m0;", "scope", "", "Ljava/lang/Object;", "lock", "e", "La2/f;", "INSTANCE", "Lb2/b;", "corruptionHandler", "<init>", "(Ljava/lang/String;Lb2/b;Lkotlin/jvm/functions/Function1;Lln/m0;)V", "datastore-preferences_release"}, k = 1, mv = {1, 5, 1})
public final class c implements fl.c<Context, f<d>> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final String f8484a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Function1<Context, List<a2.d<d>>> f8485b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final m0 f8486c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Object f8487d = new Object();

    /* renamed from: e  reason: collision with root package name */
    private volatile f<d> f8488e;

    @Metadata(bv = {}, d1 = {"\u0000\u0006\n\u0002\u0018\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\n"}, d2 = {"Ljava/io/File;", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    static final class a extends t implements Function0<File> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Context f8489l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ c f8490m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(Context context, c cVar) {
            super(0);
            this.f8489l = context;
            this.f8490m = cVar;
        }

        @NotNull
        /* renamed from: b */
        public final File invoke() {
            return b.a(this.f8489l, this.f8490m.f8484a);
        }
    }

    public c(@NotNull String str, b<d> bVar, @NotNull Function1<? super Context, ? extends List<? extends a2.d<d>>> function1, @NotNull m0 m0Var) {
        this.f8484a = str;
        this.f8485b = function1;
        this.f8486c = m0Var;
    }

    @NotNull
    /* renamed from: d */
    public f<d> a(@NotNull Context context, @NotNull l<?> lVar) {
        f<d> fVar;
        f<d> fVar2 = this.f8488e;
        if (fVar2 != null) {
            return fVar2;
        }
        synchronized (this.f8487d) {
            if (this.f8488e == null) {
                Context applicationContext = context.getApplicationContext();
                this.f8488e = d2.c.f10847a.a((b<d>) null, this.f8485b.invoke(applicationContext), this.f8486c, new a(applicationContext, this));
            }
            fVar = this.f8488e;
        }
        return fVar;
    }
}
