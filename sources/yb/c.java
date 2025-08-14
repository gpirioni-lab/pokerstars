package yb;

import android.content.Context;
import dc.b;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import xb.a;
import yb.a;

@Metadata(bv = {}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0011\u001a\u00020\r\u0012\u0006\u0010\u0017\u001a\u00020\u0012\u0012\u0006\u0010\u001d\u001a\u00020\u0018¢\u0006\u0004\b\"\u0010#J2\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tR\u0017\u0010\u0011\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001d\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lyb/c;", "", "Lk7/a;", "lpAuthenticationParams", "", "Lbc/c;", "identities", "Ldc/b;", "monitoringParams", "Lfc/a;", "callback", "", "a", "", "Ljava/lang/String;", "getBrandId", "()Ljava/lang/String;", "brandId", "Landroid/content/Context;", "b", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "Lxb/a;", "c", "Lxb/a;", "getParamsCache", "()Lxb/a;", "paramsCache", "Lyb/b;", "d", "Lyb/b;", "monitoringTaskHolder", "<init>", "(Ljava/lang/String;Landroid/content/Context;Lxb/a;)V", "monitoring_release"}, k = 1, mv = {1, 6, 0})
public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f28888a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Context f28889b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final a f28890c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private b f28891d;

    public c(@NotNull String str, @NotNull Context context, @NotNull a aVar) {
        this.f28888a = str;
        this.f28889b = context;
        this.f28890c = aVar;
        this.f28891d = new b(str, context, aVar);
    }

    public final void a(k7.a aVar, List<bc.c> list, b bVar, @NotNull fc.a aVar2) {
        a aVar3;
        if (aVar != null) {
            aVar3 = this.f28891d.a(aVar, list, bVar, aVar2);
        } else {
            aVar3 = this.f28891d.b(list, bVar, aVar2);
        }
        a.C0449a.a(aVar3, (Map) null, 1, (Object) null);
    }
}
