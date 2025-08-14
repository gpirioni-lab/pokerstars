package yb;

import android.content.Context;
import bc.c;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import xb.a;
import zb.f;
import zb.h;

@Metadata(bv = {}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0012\u001a\u00020\u000e\u0012\u0006\u0010\u0017\u001a\u00020\u0013\u0012\u0006\u0010\u001d\u001a\u00020\u0018¢\u0006\u0004\b\u001e\u0010\u001fJ(\u0010\n\u001a\u00020\t2\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0007J0\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0007R\u0017\u0010\u0012\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0017\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001d\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lyb/b;", "", "", "Lbc/c;", "identities", "Ldc/b;", "monitoringParams", "Lfc/a;", "callback", "Lyb/a;", "b", "Lk7/a;", "lpAuthenticationParams", "a", "", "Ljava/lang/String;", "getBrandId", "()Ljava/lang/String;", "brandId", "Landroid/content/Context;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "Lxb/a;", "c", "Lxb/a;", "getParamsCache", "()Lxb/a;", "paramsCache", "<init>", "(Ljava/lang/String;Landroid/content/Context;Lxb/a;)V", "monitoring_release"}, k = 1, mv = {1, 6, 0})
public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f28885a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Context f28886b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final a f28887c;

    public b(@NotNull String str, @NotNull Context context, @NotNull a aVar) {
        this.f28885a = str;
        this.f28886b = context;
        this.f28887c = aVar;
    }

    @NotNull
    public final a a(@NotNull k7.a aVar, List<c> list, dc.b bVar, @NotNull fc.a aVar2) {
        k7.a aVar3 = aVar;
        k7.a aVar4 = aVar;
        zb.b bVar2 = new zb.b(this.f28885a, aVar4, this.f28887c, aVar2, new h(this.f28885a, this.f28886b, aVar3, this.f28887c, aVar2, new f(this.f28886b, list, bVar, aVar2)));
        String str = this.f28885a;
        return new zb.c(str, hc.a.a(this.f28886b, str), this.f28887c, (k7.a) null, aVar2, bVar2);
    }

    @NotNull
    public final a b(List<c> list, dc.b bVar, @NotNull fc.a aVar) {
        f fVar = new f(this.f28886b, list, bVar, aVar);
        String str = this.f28885a;
        return new zb.c(str, hc.a.a(this.f28886b, str), this.f28887c, (k7.a) null, aVar, fVar);
    }
}
