package a5;

import b5.f;
import b5.o;
import b5.s;
import b5.s.a;
import c5.e;
import c5.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.Intrinsics;
import on.f;
import on.h;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00000\u0003B\u001f\b\u0000\u0012\u0006\u0010\r\u001a\u00020\t\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\u0004\b;\u0010<J\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004J\u0019\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\r\u001a\u00020\t8\u0000X\u0004¢\u0006\f\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u001b\u001a\u00020\u00148\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\"\u001a\u0004\u0018\u00010\u001c8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010*\u001a\u0004\u0018\u00010#8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010-\u001a\u0004\u0018\u00010#8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010%\u001a\u0004\b+\u0010'\"\u0004\b,\u0010)R$\u0010/\u001a\u0004\u0018\u00010#8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b&\u0010%\u001a\u0004\b\u0015\u0010'\"\u0004\b.\u0010)R*\u00106\u001a\n\u0012\u0004\u0012\u000201\u0018\u0001008\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b+\u00102\u001a\u0004\b$\u00103\"\u0004\b4\u00105R\u0018\u00107\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010%R$\u0010:\u001a\u0004\u0018\u00010#8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b8\u0010%\u001a\u0004\b\u000f\u0010'\"\u0004\b9\u0010)\u0002\u0004\n\u0002\b\u0019¨\u0006="}, d2 = {"La5/a;", "Lb5/s$a;", "D", "", "Lon/f;", "Lb5/g;", "i", "a", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "La5/b;", "La5/b;", "getApolloClient$apollo_runtime", "()La5/b;", "apolloClient", "Lb5/s;", "b", "Lb5/s;", "getOperation", "()Lb5/s;", "operation", "Lb5/o;", "c", "Lb5/o;", "d", "()Lb5/o;", "setExecutionContext", "(Lb5/o;)V", "executionContext", "Lc5/g;", "Lc5/g;", "f", "()Lc5/g;", "setHttpMethod", "(Lc5/g;)V", "httpMethod", "", "e", "Ljava/lang/Boolean;", "g", "()Ljava/lang/Boolean;", "setSendApqExtensions", "(Ljava/lang/Boolean;)V", "sendApqExtensions", "h", "setSendDocument", "sendDocument", "setEnableAutoPersistedQueries", "enableAutoPersistedQueries", "", "Lc5/e;", "Ljava/util/List;", "()Ljava/util/List;", "setHttpHeaders", "(Ljava/util/List;)V", "httpHeaders", "ignoreApolloClientHttpHeaders", "j", "setCanBeBatched", "canBeBatched", "<init>", "(La5/b;Lb5/s;)V", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
public final class a<D extends s.a> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final b f317a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final s<D> f318b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private o f319c = o.f8116b;

    /* renamed from: d  reason: collision with root package name */
    private g f320d;

    /* renamed from: e  reason: collision with root package name */
    private Boolean f321e;

    /* renamed from: f  reason: collision with root package name */
    private Boolean f322f;

    /* renamed from: g  reason: collision with root package name */
    private Boolean f323g;

    /* renamed from: h  reason: collision with root package name */
    private List<e> f324h;

    /* renamed from: i  reason: collision with root package name */
    private Boolean f325i;

    /* renamed from: j  reason: collision with root package name */
    private Boolean f326j;

    public a(@NotNull b bVar, @NotNull s<D> sVar) {
        this.f317a = bVar;
        this.f318b = sVar;
    }

    public final Object a(@NotNull d<? super b5.g<D>> dVar) {
        return h.N(i(), dVar);
    }

    public Boolean b() {
        return this.f326j;
    }

    public Boolean c() {
        return this.f323g;
    }

    @NotNull
    public o d() {
        return this.f319c;
    }

    public List<e> e() {
        return this.f324h;
    }

    public g f() {
        return this.f320d;
    }

    public Boolean g() {
        return this.f321e;
    }

    public Boolean h() {
        return this.f322f;
    }

    @NotNull
    public final f<b5.g<D>> i() {
        boolean z10;
        b5.f<D> c10 = new f.a(this.f318b).f(d()).o(f()).n(e()).p(g()).q(h()).e(c()).d(b()).c();
        b bVar = this.f317a;
        Boolean bool = this.f325i;
        if (bool == null || Intrinsics.a(bool, Boolean.TRUE)) {
            z10 = true;
        } else {
            z10 = false;
        }
        return bVar.a(c10, z10);
    }
}
