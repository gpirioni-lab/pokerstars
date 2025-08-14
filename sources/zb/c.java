package zb;

import com.liveperson.infra.g;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import w8.d;
import yb.a;

@Metadata(bv = {}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 )2\u00020\u0001:\u0001\bBK\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0010\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0015\u0012\u0018\u0010\"\u001a\u0014\u0012\u0006\b\u0001\u0012\u00020\u001c\u0012\b\u0012\u00060\u001dj\u0002`\u001e0\u001b\u0012\u0006\u0010&\u001a\u00020\u0001¢\u0006\u0004\b'\u0010(J\u001e\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0016R\u0017\u0010\f\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000bR\u0017\u0010\u0014\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R)\u0010\"\u001a\u0014\u0012\u0006\b\u0001\u0012\u00020\u001c\u0012\b\u0012\u00060\u001dj\u0002`\u001e0\u001b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\b\u0010!R\u0017\u0010&\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\r\u0010%¨\u0006*"}, d2 = {"Lzb/c;", "Lyb/a;", "", "", "", "args", "", "execute", "a", "Ljava/lang/String;", "getBrandId", "()Ljava/lang/String;", "brandId", "b", "getDomain", "domain", "Lxb/a;", "c", "Lxb/a;", "()Lxb/a;", "paramsCache", "Lk7/a;", "d", "Lk7/a;", "getLpAuthenticationParams", "()Lk7/a;", "lpAuthenticationParams", "Lfc/b;", "Lgc/b;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "Lfc/b;", "()Lfc/b;", "callback", "f", "Lyb/a;", "()Lyb/a;", "nextTask", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lxb/a;Lk7/a;Lfc/b;Lyb/a;)V", "g", "monitoring_release"}, k = 1, mv = {1, 6, 0})
public final class c implements yb.a {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final a f29032g = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f29033a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f29034b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final xb.a f29035c;

    /* renamed from: d  reason: collision with root package name */
    private final k7.a f29036d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final fc.b<? extends gc.b, Exception> f29037e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final yb.a f29038f;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lzb/c$a;", "", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "monitoring_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002.\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0004\u0012\b\u0012\u00060\u0005j\u0002`\u00060\u0001J0\u0010\t\u001a\u00020\b2&\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0004H\u0016J\u0018\u0010\u000b\u001a\u00020\b2\u000e\u0010\n\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006H\u0016¨\u0006\f"}, d2 = {"zb/c$b", "Lcom/liveperson/infra/g;", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "csdsUrls", "", "e", "exception", "c", "monitoring_release"}, k = 1, mv = {1, 6, 0})
    public static final class b implements g<HashMap<String, String>, Exception> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f29039a;

        b(c cVar) {
            this.f29039a = cVar;
        }

        /* access modifiers changed from: private */
        public static final void d(c cVar, Exception exc) {
            cVar.a().a(fc.c.CSDS_ERROR, exc);
        }

        /* access modifiers changed from: private */
        public static final void f(c cVar) {
            cVar.a().a(fc.c.CSDS_ERROR, null);
        }

        /* renamed from: c */
        public void onError(Exception exc) {
            u7.c.f17176a.e("CSDSTask", r7.a.ERR_0000000E, "onError: ", exc);
            wb.b.f28574a.b().g(new d(this.f29039a, exc));
        }

        /* renamed from: e */
        public void onSuccess(HashMap<String, String> hashMap) {
            if (hashMap == null || !(!hashMap.isEmpty())) {
                u7.c.f17176a.d("CSDSTask", r7.a.ERR_0000000D, "execute: Received empty CSDS domain map");
                wb.b.f28574a.b().g(new e(this.f29039a));
                return;
            }
            u7.c cVar = u7.c.f17176a;
            cVar.i("CSDSTask", hashMap.toString());
            this.f29039a.c().t(hashMap);
            cVar.a("CSDSTask", "Calling the next request...");
            a.C0449a.a(this.f29039a.b(), (Map) null, 1, (Object) null);
        }
    }

    public c(@NotNull String str, @NotNull String str2, @NotNull xb.a aVar, k7.a aVar2, @NotNull fc.b<? extends gc.b, Exception> bVar, @NotNull yb.a aVar3) {
        this.f29033a = str;
        this.f29034b = str2;
        this.f29035c = aVar;
        this.f29036d = aVar2;
        this.f29037e = bVar;
        this.f29038f = aVar3;
    }

    @NotNull
    public final fc.b<? extends gc.b, Exception> a() {
        return this.f29037e;
    }

    @NotNull
    public final yb.a b() {
        return this.f29038f;
    }

    @NotNull
    public final xb.a c() {
        return this.f29035c;
    }

    public void execute(@NotNull Map<String, ? extends Object> map) {
        List<String> list;
        u7.c.f17176a.i("CSDSTask", "executeNextTask: Starting CSDSTask");
        String str = this.f29034b;
        String str2 = this.f29033a;
        k7.a aVar = this.f29036d;
        if (aVar != null) {
            list = aVar.d();
        } else {
            list = null;
        }
        new d(str, str2, list, new b(this)).execute();
    }
}
