package zb;

import android.content.Context;
import fc.b;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import sk.y;
import u7.c;

@Metadata(bv = {}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0010\u001a\u00020\b\u0012\u0006\u0010\u0016\u001a\u00020\u0011\u0012\u0006\u0010\u001c\u001a\u00020\u0017\u0012\u0006\u0010\"\u001a\u00020\u001d\u0012\u0018\u0010(\u001a\u0014\u0012\u0006\b\u0001\u0012\u00020$\u0012\b\u0012\u00060\u0002j\u0002`\u00030#\u0012\u0006\u0010,\u001a\u00020\u0001¢\u0006\u0004\b1\u00102J\u0014\u0010\u0006\u001a\u00020\u00052\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0002J\u001e\u0010\u000b\u001a\u00020\u00052\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007H\u0016R\u0017\u0010\u0010\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u001c\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\"\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R)\u0010(\u001a\u0014\u0012\u0006\b\u0001\u0012\u00020$\u0012\b\u0012\u00060\u0002j\u0002`\u00030#8\u0006¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010,\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u001e\u0010+R\u0014\u0010.\u001a\u00020\b8\u0002XD¢\u0006\u0006\n\u0004\b-\u0010\rR\u0018\u00100\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u0010\r¨\u00063"}, d2 = {"Lzb/h;", "Lyb/a;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "", "e", "", "", "", "args", "execute", "a", "Ljava/lang/String;", "getBrandId", "()Ljava/lang/String;", "brandId", "Landroid/content/Context;", "b", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "Lk7/a;", "c", "Lk7/a;", "getLpAuthenticationParams", "()Lk7/a;", "lpAuthenticationParams", "Lxb/a;", "d", "Lxb/a;", "getParamsCache", "()Lxb/a;", "paramsCache", "Lfc/b;", "Lgc/b;", "Lfc/b;", "getCallback", "()Lfc/b;", "callback", "f", "Lyb/a;", "()Lyb/a;", "nextTask", "g", "TAG", "h", "connectorId", "<init>", "(Ljava/lang/String;Landroid/content/Context;Lk7/a;Lxb/a;Lfc/b;Lyb/a;)V", "monitoring_release"}, k = 1, mv = {1, 6, 0})
public final class h implements yb.a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f29050a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Context f29051b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final k7.a f29052c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final xb.a f29053d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final b<? extends gc.b, Exception> f29054e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final yb.a f29055f;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final String f29056g = "IdpTask";

    /* renamed from: h  reason: collision with root package name */
    private String f29057h;

    @Metadata(bv = {}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\f"}, d2 = {"zb/h$a", "Ll7/a;", "Ln8/a;", "consumer", "", "c", "oldConsumer", "newConsumer", "b", "Lo8/a;", "error", "a", "monitoring_release"}, k = 1, mv = {1, 6, 0})
    public static final class a implements l7.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ h f29058a;

        a(h hVar) {
            this.f29058a = hVar;
        }

        public void a(@NotNull o8.a aVar) {
            c cVar = c.f17176a;
            String b10 = this.f29058a.f29056g;
            cVar.p(b10, "onAuthFailed: " + aVar);
            Exception a10 = aVar.a();
            if (a10 != null) {
                this.f29058a.e(a10);
            }
        }

        public void b(@NotNull n8.a aVar, @NotNull n8.a aVar2) {
        }

        public void c(@NotNull n8.a aVar) {
            c cVar = c.f17176a;
            String b10 = this.f29058a.f29056g;
            cVar.i(b10, "On Auth success: " + cVar.m(aVar));
            this.f29058a.d().execute(m0.f(y.a("token", aVar.d())));
        }
    }

    public h(@NotNull String str, @NotNull Context context, @NotNull k7.a aVar, @NotNull xb.a aVar2, @NotNull b<? extends gc.b, Exception> bVar, @NotNull yb.a aVar3) {
        this.f29050a = str;
        this.f29051b = context;
        this.f29052c = aVar;
        this.f29053d = aVar2;
        this.f29054e = bVar;
        this.f29055f = aVar3;
    }

    /* access modifiers changed from: private */
    public final void e(Exception exc) {
        wb.b.f28574a.b().g(new g(this, exc));
    }

    /* access modifiers changed from: private */
    public static final void f(h hVar, Exception exc) {
        hVar.f29054e.a(fc.c.IDP_ERROR, exc);
    }

    @NotNull
    public final yb.a d() {
        return this.f29055f;
    }

    public void execute(@NotNull Map<String, ? extends Object> map) {
        boolean z10;
        c cVar = c.f17176a;
        String str = this.f29056g;
        cVar.i(str, "executeNextTask: Starting " + this.f29056g);
        this.f29057h = (String) map.get("connectorId");
        String h10 = this.f29053d.h();
        if (h10 == null || h10.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!(true ^ z10)) {
            h10 = null;
        }
        String str2 = h10;
        if (str2 == null) {
            e(new Exception("Domain not found"));
            return;
        }
        new w8.b(this.f29051b, this.f29050a, str2, this.f29052c, this.f29053d.g(), this.f29052c.d(), (String) null, this.f29057h, false, new a(this)).p();
    }
}
