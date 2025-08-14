package am;

import bm.n;
import em.y;
import em.z;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import pl.f1;
import pl.m;

public final class h implements k {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final g f41041a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final m f41042b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final int f41043c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final Map<y, Integer> f41044d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final bn.h<y, n> f41045e;

    static final class a extends t implements Function1<y, n> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ h f41046l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(h hVar) {
            super(1);
            this.f41046l = hVar;
        }

        /* renamed from: a */
        public final n invoke(@NotNull y yVar) {
            Integer num = (Integer) this.f41046l.f41044d.get(yVar);
            if (num == null) {
                return null;
            }
            h hVar = this.f41046l;
            return new n(a.h(a.a(hVar.f41041a, hVar), hVar.f41042b.getAnnotations()), yVar, hVar.f41043c + num.intValue(), hVar.f41042b);
        }
    }

    public h(@NotNull g gVar, @NotNull m mVar, @NotNull z zVar, int i10) {
        this.f41041a = gVar;
        this.f41042b = mVar;
        this.f41043c = i10;
        this.f41044d = jn.a.d(zVar.getTypeParameters());
        this.f41045e = gVar.e().g(new a(this));
    }

    public f1 a(@NotNull y yVar) {
        n invoke = this.f41045e.invoke(yVar);
        return invoke != null ? invoke : this.f41041a.f().a(yVar);
    }
}
