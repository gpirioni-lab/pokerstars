package a9;

import com.liveperson.infra.g;
import com.nimbusds.jose.shaded.gson.e;
import com.nimbusds.jose.shaded.gson.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import u7.c;
import z8.f;

@Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0014\u001a\u00020\u000e\u0012\u0006\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0016\u0010\r\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016R\u0016\u0010\u0010\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0016\u0010\u0013\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0012¨\u0006\u0018"}, d2 = {"La9/b;", "La9/a;", "Lv8/c;", "httpPostRequest", "", "d", "Lcom/nimbusds/jose/shaded/gson/l;", "requestBody", "c", "b", "", "Lb9/f;", "spans", "a", "", "Ljava/lang/String;", "mEndpoint", "Lb9/b;", "Lb9/b;", "mResource", "endpoint", "resource", "<init>", "(Ljava/lang/String;Lb9/b;)V", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class b implements a {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f17220c = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private String f17221a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private b9.b f17222b;

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"La9/b$a;", "", "", "OTLP_EXPORTER_REQUEST_TIMEOUT", "I", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\t"}, d2 = {"a9/b$b", "Lcom/liveperson/infra/g;", "", "Ljava/lang/Exception;", "value", "", "b", "exception", "a", "infra_release"}, k = 1, mv = {1, 6, 0})
    /* renamed from: a9.b$b  reason: collision with other inner class name */
    public static final class C0244b implements g<String, Exception> {
        C0244b() {
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            c.f17176a.a("OtlpHttpExporter", "onError");
        }

        /* renamed from: b */
        public void onSuccess(String str) {
            c.f17176a.a("OtlpHttpExporter", "onSuccess");
        }
    }

    public b(@NotNull String str, @NotNull b9.b bVar) {
        this.f17221a = str;
        this.f17222b = bVar;
    }

    private final void b(v8.c cVar) {
        cVar.a("Content-type", "application/json");
        cVar.a("Accept", "application/json");
    }

    private final v8.c c(l lVar) {
        v8.c cVar = new v8.c(this.f17221a, f.NOT_TRACKING);
        cVar.m(new c(lVar));
        b(cVar);
        cVar.n(new C0244b());
        return cVar;
    }

    private final void d(v8.c cVar) {
        c cVar2 = c.f17176a;
        cVar2.a("OtlpHttpExporter", "Otel sendPostRequest: url : " + cVar.h());
        cVar.p(30000);
        s8.c.d(cVar);
    }

    public void a(@NotNull List<b9.f> list) {
        l c10 = new e().k(z8.g.f18991a.a(this.f17222b, list)).c();
        if (c10 != null) {
            c cVar = c.f17176a;
            cVar.a("OtlpHttpExporter", "Otel export body: " + c10);
            d(c(c10));
        }
    }
}
