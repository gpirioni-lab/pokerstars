package xb;

import android.content.Context;
import android.content.res.Resources;
import bc.c;
import com.liveperson.infra.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.b;

@Metadata(bv = {}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 42\u00020\u00012\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0005¢\u0006\u0004\bG\u0010\u0014J\b\u0010\u0003\u001a\u00020\u0002H\u0002J>\u0010\u000b\u001a\u00020\n2\"\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u00062\u0006\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0002J,\u0010\f\u001a\u00020\n2\"\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u0006H\u0016J\b\u0010\r\u001a\u00020\u0002H\u0016R\u0017\u0010\u0011\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R$\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010\"\u0004\b\u0013\u0010\u0014R$\u0010\u0019\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0014R$\u0010\u001d\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u000e\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0014R$\u0010 \u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u000e\u001a\u0004\b\u001e\u0010\u0010\"\u0004\b\u001f\u0010\u0014R$\u0010#\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b!\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010\"\u0004\b\"\u0010\u0014R*\u0010,\u001a\u00020$2\u0006\u0010%\u001a\u00020$8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R.\u0010/\u001a\u0004\u0018\u00010\u00052\b\u0010%\u001a\u0004\u0018\u00010\u00058\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u000e\u001a\u0004\b-\u0010\u0010\"\u0004\b.\u0010\u0014R.\u00103\u001a\u0004\u0018\u00010\u00052\b\u0010%\u001a\u0004\u0018\u00010\u00058\u0006@FX\u000e¢\u0006\u0012\n\u0004\b0\u0010\u000e\u001a\u0004\b1\u0010\u0010\"\u0004\b2\u0010\u0014R.\u00105\u001a\u0004\u0018\u00010\u00052\b\u0010%\u001a\u0004\u0018\u00010\u00058\u0006@FX\u000e¢\u0006\u0012\n\u0004\b-\u0010\u000e\u001a\u0004\b!\u0010\u0010\"\u0004\b4\u0010\u0014R.\u00107\u001a\u0004\u0018\u00010\u00052\b\u0010%\u001a\u0004\u0018\u00010\u00058\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u000e\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b6\u0010\u0014R*\u0010=\u001a\u00020\n2\u0006\u0010%\u001a\u00020\n8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b1\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<RJ\u0010E\u001a\u0012\u0012\u0004\u0012\u00020?0>j\b\u0012\u0004\u0012\u00020?`@2\u0016\u0010%\u001a\u0012\u0012\u0004\u0012\u00020?0>j\b\u0012\u0004\u0012\u00020?`@8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b6\u0010A\u001a\u0004\b0\u0010B\"\u0004\bC\u0010DR\u0011\u0010F\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b&\u0010\u0010¨\u0006H"}, d2 = {"Lxb/a;", "", "", "b", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "csdsDomains", "csdsDomainKey", "oldDomainValue", "", "u", "t", "a", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "brandId", "getCsdsMainDomain", "setCsdsMainDomain", "(Ljava/lang/String;)V", "csdsMainDomain", "c", "k", "setSharkDomain", "sharkDomain", "d", "getLoggosDomain", "setLoggosDomain", "loggosDomain", "h", "setIdpDomain", "idpDomain", "f", "setAcCdnDomain", "acCdnDomain", "", "value", "g", "J", "getLastCsdsUpdateTimestamp", "()J", "o", "(J)V", "lastCsdsUpdateTimestamp", "j", "r", "sessionId", "i", "l", "s", "visitorId", "n", "connectorId", "m", "appInstallId", "Z", "getSdkInfoSent", "()Z", "q", "(Z)V", "sdkInfoSent", "Ljava/util/ArrayList;", "Lbc/c;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "p", "(Ljava/util/ArrayList;)V", "monitoringIdentities", "hostVersion", "<init>", "monitoring_release"}, k = 1, mv = {1, 6, 0})
public class a {
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public static final C0447a f28837n = new C0447a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f28838a;

    /* renamed from: b  reason: collision with root package name */
    private String f28839b;

    /* renamed from: c  reason: collision with root package name */
    private String f28840c;

    /* renamed from: d  reason: collision with root package name */
    private String f28841d;

    /* renamed from: e  reason: collision with root package name */
    private String f28842e;

    /* renamed from: f  reason: collision with root package name */
    private String f28843f;

    /* renamed from: g  reason: collision with root package name */
    private long f28844g;

    /* renamed from: h  reason: collision with root package name */
    private String f28845h;

    /* renamed from: i  reason: collision with root package name */
    private String f28846i;

    /* renamed from: j  reason: collision with root package name */
    private String f28847j;

    /* renamed from: k  reason: collision with root package name */
    private String f28848k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f28849l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private ArrayList<c> f28850m = new ArrayList<>();

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000e\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u0004¨\u0006\u0012"}, d2 = {"Lxb/a$a;", "", "", "APP_INSTALL_ID_KEY", "Ljava/lang/String;", "CONNECTOR_ID_KEY", "CSDS_ACCDN_DOMAIN_KEY", "CSDS_IDP_DOMAIN_KEY", "CSDS_LOGGOS_DOMAIN_KEY", "CSDS_SHARK_DOMAIN_KEY", "LAST_CSDS_UPDATE_TIMESTAMP_KEY", "MONITORING_IDENTITIES_KEY", "SDK_INFO_SEND_KEY", "SESSION_ID_KEY", "TAG", "VISITOR_ID_KEY", "<init>", "()V", "monitoring_release"}, k = 1, mv = {1, 6, 0})
    /* renamed from: xb.a$a  reason: collision with other inner class name */
    public static final class C0447a {
        private C0447a() {
        }

        public /* synthetic */ C0447a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public a(@NotNull String str) {
        Resources resources;
        Resources resources2;
        this.f28838a = str;
        String str2 = null;
        this.f28840c = b.e().i("smt", str, (String) null);
        this.f28841d = b.e().i("loggos", str, (String) null);
        this.f28842e = b.e().i("idp", str, (String) null);
        this.f28843f = b.e().i("acCdnDomain", str, (String) null);
        o(b.e().g("lastCsdsUpdateTimestampKey", str, 0));
        r(b.e().i("sessionIdKey", str, (String) null));
        s(b.e().i("visitorIdKey", str, (String) null));
        n(b.e().i("connectorIdKey", str, (String) null));
        m(b.e().i("appInstallIdKey", str, (String) null));
        q(b.e().d("sdkInfoSendKey", str, false));
        Set<String> h10 = b.e().h("monitoringIdentitiesKey", str, new LinkedHashSet());
        ArrayList arrayList = new ArrayList(s.u(h10, 10));
        for (String str3 : h10) {
            arrayList.add(new c(s.i1(str3, ":", (String) null, 2, (Object) null), s.a1(str3, ":", (String) null, 2, (Object) null)));
        }
        p(new ArrayList(arrayList));
        if (r.R(this.f28838a, "qa", false, 2, (Object) null) || r.R(this.f28838a, "le", false, 2, (Object) null)) {
            Context a10 = wb.b.f28574a.b().a();
            if (!(a10 == null || (resources = a10.getResources()) == null)) {
                str2 = resources.getString(q8.a.f18770a);
            }
        } else {
            Context a11 = wb.b.f28574a.b().a();
            if (!(a11 == null || (resources2 = a11.getResources()) == null)) {
                str2 = resources2.getString(q8.a.f18771b);
            }
        }
        this.f28839b = str2;
    }

    private final void b() {
        this.f28840c = null;
        this.f28841d = null;
        this.f28843f = null;
    }

    private final boolean u(HashMap<String, String> hashMap, String str, String str2) {
        String str3 = hashMap.get(str);
        boolean z10 = false;
        if (str3 != null) {
            b.e().n(str, this.f28838a, str3);
            if (str2 != null && !Intrinsics.a(str3, str2)) {
                z10 = true;
            }
            switch (str.hashCode()) {
                case -1097337145:
                    if (str.equals("loggos")) {
                        this.f28841d = str3;
                        break;
                    }
                    break;
                case 104117:
                    if (str.equals("idp")) {
                        this.f28842e = str3;
                        break;
                    }
                    break;
                case 114010:
                    if (str.equals("smt")) {
                        this.f28840c = str3;
                        break;
                    }
                    break;
                case 2050180431:
                    if (str.equals("acCdnDomain")) {
                        this.f28843f = str3;
                        break;
                    }
                    break;
            }
        }
        return z10;
    }

    public void a() {
        b.e().j("smt", this.f28838a);
        b.e().j("loggos", this.f28838a);
        b.e().j("idp", this.f28838a);
        b.e().j("acCdnDomain", this.f28838a);
        b.e().j("lastCsdsUpdateTimestampKey", this.f28838a);
        b.e().j("sessionIdKey", this.f28838a);
        b.e().j("visitorIdKey", this.f28838a);
        b.e().j("appInstallIdKey", this.f28838a);
        b.e().j("sdkInfoSendKey", this.f28838a);
        b.e().j("monitoringIdentitiesKey", this.f28838a);
        this.f28839b = null;
        b();
        o(0);
        r((String) null);
        s((String) null);
        n((String) null);
        m((String) null);
        q(false);
        this.f28850m.clear();
    }

    public final String c() {
        return this.f28843f;
    }

    public final String d() {
        return this.f28848k;
    }

    @NotNull
    public final String e() {
        return this.f28838a;
    }

    public final String f() {
        return this.f28847j;
    }

    @NotNull
    public final String g() {
        return b.e().i(i.SDK_VERSION, "", "");
    }

    public final String h() {
        return this.f28842e;
    }

    @NotNull
    public final ArrayList<c> i() {
        return this.f28850m;
    }

    public final String j() {
        return this.f28845h;
    }

    public final String k() {
        return this.f28840c;
    }

    public final String l() {
        return this.f28846i;
    }

    public final void m(String str) {
        this.f28848k = str;
        b.e().n("appInstallIdKey", this.f28838a, str);
    }

    public final void n(String str) {
        this.f28847j = str;
        b.e().n("connectorIdKey", this.f28838a, str);
    }

    public final void o(long j10) {
        this.f28844g = j10;
        b.e().m("lastCsdsUpdateTimestampKey", this.f28838a, j10);
    }

    public final void p(@NotNull ArrayList<c> arrayList) {
        this.f28850m = arrayList;
        if (!arrayList.isEmpty()) {
            b e10 = b.e();
            String str = this.f28838a;
            ArrayList arrayList2 = new ArrayList(s.u(arrayList, 10));
            for (c cVar : arrayList) {
                arrayList2.add(cVar.a() + " : " + cVar.b());
            }
            e10.o("monitoringIdentitiesKey", str, z.W0(arrayList2));
        }
    }

    public final void q(boolean z10) {
        this.f28849l = z10;
        b.e().k("sdkInfoSendKey", this.f28838a, z10);
    }

    public final void r(String str) {
        this.f28845h = str;
        b.e().n("sessionIdKey", this.f28838a, str);
    }

    public final void s(String str) {
        this.f28846i = str;
        b.e().n("visitorIdKey", this.f28838a, str);
    }

    public boolean t(@NotNull HashMap<String, String> hashMap) {
        if (hashMap.isEmpty()) {
            u7.c.f17176a.d("MonitoringParamsCache", r7.a.ERR_00000001, "updateCsdsDomains: no domains received");
            return false;
        }
        boolean u10 = u(hashMap, "smt", this.f28840c);
        boolean z10 = true;
        if (u(hashMap, "loggos", this.f28841d)) {
            u10 = true;
        }
        if (u(hashMap, "idp", this.f28842e)) {
            u10 = true;
        }
        if (!u(hashMap, "acCdnDomain", this.f28843f)) {
            z10 = u10;
        }
        o(System.currentTimeMillis());
        return z10;
    }
}
