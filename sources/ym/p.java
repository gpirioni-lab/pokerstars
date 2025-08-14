package ym;

import an.f;
import an.i;
import bn.n;
import im.l;
import im.m;
import java.util.ArrayList;
import java.util.Collection;
import km.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import nm.c;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.h0;

public abstract class p extends o {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final km.a f47021h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public final f f47022i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final d f47023j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final x f47024k;

    /* renamed from: l  reason: collision with root package name */
    private m f47025l;

    /* renamed from: m  reason: collision with root package name */
    private h f47026m;

    static final class a extends t implements Function1<nm.b, a1> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ p f47027l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(p pVar) {
            super(1);
            this.f47027l = pVar;
        }

        @NotNull
        /* renamed from: a */
        public final a1 invoke(@NotNull nm.b bVar) {
            f K0 = this.f47027l.f47022i;
            return K0 != null ? K0 : a1.f45488a;
        }
    }

    static final class b extends t implements Function0<Collection<? extends nm.f>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ p f47028l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(p pVar) {
            super(0);
            this.f47028l = pVar;
        }

        @NotNull
        public final Collection<nm.f> invoke() {
            Collection<nm.b> b10 = this.f47028l.H0().b();
            ArrayList<nm.b> arrayList = new ArrayList<>();
            for (T next : b10) {
                nm.b bVar = (nm.b) next;
                if (!bVar.l() && !i.f46978c.a().contains(bVar)) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList(s.u(arrayList, 10));
            for (nm.b j10 : arrayList) {
                arrayList2.add(j10.j());
            }
            return arrayList2;
        }
    }

    public p(@NotNull c cVar, @NotNull n nVar, @NotNull h0 h0Var, @NotNull m mVar, @NotNull km.a aVar, f fVar) {
        super(cVar, nVar, h0Var);
        this.f47021h = aVar;
        this.f47022i = fVar;
        d dVar = new d(mVar.J(), mVar.I());
        this.f47023j = dVar;
        this.f47024k = new x(mVar, dVar, aVar, new a(this));
        this.f47025l = mVar;
    }

    public void J0(@NotNull k kVar) {
        m mVar = this.f47025l;
        if (mVar != null) {
            this.f47025l = null;
            l H = mVar.H();
            d dVar = this.f47023j;
            km.a aVar = this.f47021h;
            f fVar = this.f47022i;
            this.f47026m = new i(this, H, dVar, aVar, fVar, kVar, "scope of " + this, new b(this));
            return;
        }
        throw new IllegalStateException("Repeated call to DeserializedPackageFragmentImpl::initialize".toString());
    }

    @NotNull
    /* renamed from: L0 */
    public x H0() {
        return this.f47024k;
    }

    @NotNull
    public h m() {
        h hVar = this.f47026m;
        if (hVar == null) {
            return null;
        }
        return hVar;
    }
}
