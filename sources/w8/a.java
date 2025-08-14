package w8;

import com.liveperson.infra.c;
import com.liveperson.infra.g;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001BC\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000f\u0012\u0016\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0016j\u0002`\u00170\u0015¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016R\u0016\u0010\n\u001a\u0004\u0018\u00010\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\t\u001a\u0004\b\f\u0010\rR\u001f\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R'\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0016j\u0002`\u00170\u00158\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0010\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00028\u0002XD¢\u0006\u0006\n\u0004\b\u001b\u0010\tR\u0014\u0010\u001e\u001a\u00020\u00028\u0002XD¢\u0006\u0006\n\u0004\b\u001d\u0010\t¨\u0006!"}, d2 = {"Lw8/a;", "Lcom/liveperson/infra/c;", "", "value", "", "d", "", "execute", "a", "Ljava/lang/String;", "requestDomain", "b", "getBrandId", "()Ljava/lang/String;", "brandId", "", "c", "Ljava/util/List;", "getCertificates", "()Ljava/util/List;", "certificates", "Lcom/liveperson/infra/g;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lcom/liveperson/infra/g;", "()Lcom/liveperson/infra/g;", "callback", "e", "TAG", "f", "ACCDN_URL", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/liveperson/infra/g;)V", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class a implements c {

    /* renamed from: a  reason: collision with root package name */
    private final String f18809a;

    /* renamed from: b  reason: collision with root package name */
    private final String f18810b;

    /* renamed from: c  reason: collision with root package name */
    private final List<String> f18811c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final g<String, Exception> f18812d;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final String f18813e = "ACCDNConnectorsRequest";
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final String f18814f = "https://%s/api/account/%s/configuration/le-connectors/all-connectors";

    @Metadata(bv = {}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003j\u0002`\u00040\u0001J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u000e\u0010\b\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004H\u0016¨\u0006\n"}, d2 = {"w8/a$a", "Lcom/liveperson/infra/g;", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "value", "", "b", "exception", "a", "infra_release"}, k = 1, mv = {1, 6, 0})
    /* renamed from: w8.a$a  reason: collision with other inner class name */
    public static final class C0267a implements g<String, Exception> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f18815a;

        C0267a(a aVar) {
            this.f18815a = aVar;
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            u7.c cVar = u7.c.f17176a;
            String a10 = this.f18815a.f18813e;
            cVar.p(a10, "Failed to get connector information: " + exc);
            this.f18815a.c().onError(exc);
        }

        /* renamed from: b */
        public void onSuccess(String str) {
            u7.c cVar = u7.c.f17176a;
            String a10 = this.f18815a.f18813e;
            cVar.i(a10, "Successfully got connector information: " + str);
            if (str == null || this.f18815a.d(str)) {
                this.f18815a.c().onError(new Exception(str));
            } else {
                this.f18815a.c().onSuccess(str);
            }
        }
    }

    public a(String str, String str2, List<String> list, @NotNull g<String, Exception> gVar) {
        this.f18809a = str;
        this.f18810b = str2;
        this.f18811c = list;
        this.f18812d = gVar;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Can't wrap try/catch for region: R(3:5|6|(1:8)) */
    /* JADX WARNING: Code restructure failed: missing block: B:6:?, code lost:
        r2 = new org.json.JSONObject(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0019, code lost:
        if (r2.has(com.google.firebase.messaging.Constants.IPC_BUNDLE_KEY_SEND_ERROR) != false) goto L_0x001b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001b, code lost:
        r7 = u7.c.f17176a;
        r3 = r6.f18813e;
        r7.p(r3, "Got error response: " + r2.get(com.google.firebase.messaging.Constants.IPC_BUNDLE_KEY_SEND_ERROR));
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0010 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean d(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = "error"
            r1 = 1
            org.json.JSONArray r2 = new org.json.JSONArray     // Catch:{ JSONException -> 0x0010 }
            r2.<init>(r7)     // Catch:{ JSONException -> 0x0010 }
            int r7 = r2.length()     // Catch:{ JSONException -> 0x0010 }
            if (r7 <= 0) goto L_0x0037
            r7 = 0
            return r7
        L_0x0010:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ Exception -> 0x0037 }
            r2.<init>(r7)     // Catch:{ Exception -> 0x0037 }
            boolean r7 = r2.has(r0)     // Catch:{ Exception -> 0x0037 }
            if (r7 == 0) goto L_0x0037
            u7.c r7 = u7.c.f17176a     // Catch:{ Exception -> 0x0037 }
            java.lang.String r3 = r6.f18813e     // Catch:{ Exception -> 0x0037 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0037 }
            r4.<init>()     // Catch:{ Exception -> 0x0037 }
            java.lang.String r5 = "Got error response: "
            r4.append(r5)     // Catch:{ Exception -> 0x0037 }
            java.lang.Object r0 = r2.get(r0)     // Catch:{ Exception -> 0x0037 }
            r4.append(r0)     // Catch:{ Exception -> 0x0037 }
            java.lang.String r0 = r4.toString()     // Catch:{ Exception -> 0x0037 }
            r7.p(r3, r0)     // Catch:{ Exception -> 0x0037 }
        L_0x0037:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: w8.a.d(java.lang.String):boolean");
    }

    @NotNull
    public final g<String, Exception> c() {
        return this.f18812d;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0016  */
    /* JADX WARNING: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void execute() {
        /*
            r6 = this;
            java.lang.String r0 = r6.f18809a
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0013
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x000e
            r0 = 1
            goto L_0x000f
        L_0x000e:
            r0 = 0
        L_0x000f:
            if (r0 != r1) goto L_0x0013
            r0 = 1
            goto L_0x0014
        L_0x0013:
            r0 = 0
        L_0x0014:
            if (r0 == 0) goto L_0x004d
            u7.c r0 = u7.c.f17176a
            java.lang.String r3 = r6.f18813e
            java.lang.String r4 = "Sending ACCDN connectors request..."
            r0.i(r3, r4)
            kotlin.jvm.internal.s0 r0 = kotlin.jvm.internal.s0.f39155a
            java.lang.String r0 = r6.f18814f
            r3 = 2
            java.lang.Object[] r4 = new java.lang.Object[r3]
            java.lang.String r5 = r6.f18809a
            r4[r2] = r5
            java.lang.String r2 = r6.f18810b
            r4[r1] = r2
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r4, r3)
            java.lang.String r0 = java.lang.String.format(r0, r1)
            v8.a r1 = new v8.a
            z8.f r2 = z8.f.ACCDN_CONNECTORS_REQ
            r1.<init>(r0, r2)
            java.util.List<java.lang.String> r0 = r6.f18811c
            r1.o(r0)
            w8.a$a r0 = new w8.a$a
            r0.<init>(r6)
            r1.n(r0)
            s8.c.d(r1)
        L_0x004d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: w8.a.execute():void");
    }
}
