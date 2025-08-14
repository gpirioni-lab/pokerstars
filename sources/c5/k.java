package c5;

import b5.x;
import f5.b;
import f5.c;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import okio.e;
import okio.f;
import okio.h;
import okio.p;
import org.jetbrains.annotations.NotNull;
import sk.m;
import sk.y;

@Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ\u001c\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0002J\u0014\u0010\f\u001a\u00020\u000b*\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0002J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\bH\u0016R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00038\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0018\u001a\u00020\u00038\u0016X\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198VX\u0002¢\u0006\f\n\u0004\b\f\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lc5/k;", "Lc5/d;", "", "", "Lb5/x;", "uploads", "Lokio/h;", "d", "Lokio/f;", "", "writeUploadContents", "", "e", "bufferedSink", "a", "Ljava/util/Map;", "b", "Lokio/h;", "operationByteString", "c", "Ljava/lang/String;", "boundary", "getContentType", "()Ljava/lang/String;", "contentType", "", "Lsk/m;", "getContentLength", "()J", "contentLength", "<init>", "(Ljava/util/Map;Lokio/h;)V", "apollo-api"}, k = 1, mv = {1, 5, 1})
public final class k implements d {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Map<String, x> f8543a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final h f8544b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f8545c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f8546d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final m f8547e = o.a(new a(this));

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "b", "()Ljava/lang/Long;"}, k = 3, mv = {1, 5, 1})
    static final class a extends t implements Function0<Long> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ k f8548l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(k kVar) {
            super(0);
            this.f8548l = kVar;
        }

        @NotNull
        /* renamed from: b */
        public final Long invoke() {
            a aVar = new a(p.b());
            f c10 = p.c(aVar);
            this.f8548l.e(c10, false);
            c10.flush();
            long a10 = aVar.a();
            long j10 = 0;
            for (x contentLength : this.f8548l.f8543a.values()) {
                j10 += contentLength.getContentLength();
            }
            return Long.valueOf(a10 + j10);
        }
    }

    public k(@NotNull Map<String, ? extends x> map, @NotNull h hVar) {
        this.f8543a = map;
        this.f8544b = hVar;
        String uuid = UUID.randomUUID().toString();
        this.f8545c = uuid;
        this.f8546d = "multipart/form-data; boundary=" + uuid;
    }

    private final h d(Map<String, ? extends x> map) {
        e eVar = new e();
        c cVar = new c(eVar, (String) null);
        Set<Map.Entry<String, ? extends x>> entrySet = map.entrySet();
        ArrayList arrayList = new ArrayList(s.u(entrySet, 10));
        int i10 = 0;
        for (T next : entrySet) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                r.t();
            }
            arrayList.add(y.a(String.valueOf(i10), q.e(((Map.Entry) next).getKey())));
            i10 = i11;
        }
        b.a(cVar, n0.t(arrayList));
        return eVar.F0();
    }

    /* access modifiers changed from: private */
    public final void e(f fVar, boolean z10) {
        fVar.O("--" + this.f8545c + "\r\n");
        fVar.O("Content-Disposition: form-data; name=\"operations\"\r\n");
        fVar.O("Content-Type: application/json\r\n");
        fVar.O("Content-Length: " + this.f8544b.size() + "\r\n");
        fVar.O("\r\n");
        fVar.O0(this.f8544b);
        h d10 = d(this.f8543a);
        fVar.O("\r\n--" + this.f8545c + "\r\n");
        fVar.O("Content-Disposition: form-data; name=\"map\"\r\n");
        fVar.O("Content-Type: application/json\r\n");
        fVar.O("Content-Length: " + d10.size() + "\r\n");
        fVar.O("\r\n");
        fVar.O0(d10);
        int i10 = 0;
        for (T next : this.f8543a.values()) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                r.t();
            }
            x xVar = (x) next;
            fVar.O("\r\n--" + this.f8545c + "\r\n");
            fVar.O("Content-Disposition: form-data; name=\"" + i10 + '\"');
            if (xVar.getFileName() != null) {
                fVar.O("; filename=\"" + xVar.getFileName() + '\"');
            }
            fVar.O("\r\n");
            fVar.O("Content-Type: " + xVar.getContentType() + "\r\n");
            long contentLength = xVar.getContentLength();
            if (contentLength != -1) {
                fVar.O("Content-Length: " + contentLength + "\r\n");
            }
            fVar.O("\r\n");
            if (z10) {
                xVar.a(fVar);
            }
            i10 = i11;
        }
        fVar.O("\r\n--" + this.f8545c + "--\r\n");
    }

    public void a(@NotNull f fVar) {
        e(fVar, true);
    }

    public long getContentLength() {
        return ((Number) this.f8547e.getValue()).longValue();
    }

    @NotNull
    public String getContentType() {
        return this.f8546d;
    }
}
