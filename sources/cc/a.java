package cc;

import bc.d;
import com.liveperson.infra.g;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import s9.c0;
import u7.c;
import z8.f;

@Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0003B%\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u000e\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0004R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\f\u0010\nR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\b\u001a\u0004\b\u000e\u0010\nR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcc/a;", "", "", "a", "", "acCdnResponse", "c", "b", "Ljava/lang/String;", "getCampaignId", "()Ljava/lang/String;", "campaignId", "getEngagementId", "engagementId", "getEngagementRevision", "engagementRevision", "Lxb/a;", "d", "Lxb/a;", "mParamsCache", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "e", "monitoring_release"}, k = 1, mv = {1, 6, 0})
public final class a {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final C0282a f20691e = new C0282a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final String f20692a;

    /* renamed from: b  reason: collision with root package name */
    private final String f20693b;

    /* renamed from: c  reason: collision with root package name */
    private final String f20694c;

    /* renamed from: d  reason: collision with root package name */
    private xb.a f20695d = wb.b.f28574a.b().c();

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lcc/a$a;", "", "", "ACCDN_URL", "Ljava/lang/String;", "TAG", "<init>", "()V", "monitoring_release"}, k = 1, mv = {1, 6, 0})
    /* renamed from: cc.a$a  reason: collision with other inner class name */
    public static final class C0282a {
        private C0282a() {
        }

        public /* synthetic */ C0282a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003j\u0002`\u00040\u0001J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016J\u0014\u0010\t\u001a\u00020\u00062\n\u0010\b\u001a\u00060\u0003j\u0002`\u0004H\u0016¨\u0006\n"}, d2 = {"cc/a$b", "Lcom/liveperson/infra/g;", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "response", "", "b", "exception", "a", "monitoring_release"}, k = 1, mv = {1, 6, 0})
    public static final class b implements g<String, Exception> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f20696a;

        b(a aVar) {
            this.f20696a = aVar;
        }

        /* renamed from: a */
        public void onError(@NotNull Exception exc) {
            c.f17176a.e("ACCDNRequest", r7.a.ERR_00000050, "Failed to get engagement language.", exc);
        }

        /* renamed from: b */
        public void onSuccess(@NotNull String str) {
            c cVar = c.f17176a;
            cVar.a("ACCDNRequest", "AcCdn response: " + str);
            this.f20696a.c(str);
        }
    }

    public a(String str, String str2, String str3) {
        this.f20692a = str;
        this.f20693b = str2;
        this.f20694c = str3;
    }

    public void a() {
        String b10 = b();
        c cVar = c.f17176a;
        cVar.a("ACCDNRequest", "acCdn request url: " + b10);
        v8.a aVar = new v8.a(b10, f.ACCDN_ENGAGEMENT_REQ);
        aVar.n(new b(this));
        s8.c.d(aVar);
    }

    @NotNull
    public final String b() {
        s0 s0Var = s0.f39155a;
        Object[] objArr = new Object[5];
        xb.a aVar = this.f20695d;
        String str = null;
        objArr[0] = aVar != null ? aVar.c() : null;
        xb.a aVar2 = this.f20695d;
        if (aVar2 != null) {
            str = aVar2.e();
        }
        objArr[1] = str;
        objArr[2] = this.f20692a;
        objArr[3] = this.f20693b;
        objArr[4] = this.f20694c;
        return String.format("https://%1$s/api/account/%2$s/configuration/le-campaigns/campaigns/%3$s/engagements/%4$s/revision/%5$s/?v=3.0", Arrays.copyOf(objArr, 5));
    }

    public final void c(@NotNull String str) {
        try {
            c0.b().h(new JSONObject(str).getString(d.f20610l));
        } catch (Exception e10) {
            c.f17176a.e("ACCDNRequest", r7.a.ERR_00000051, "Failed to parse engagement language.", e10);
        }
    }
}
