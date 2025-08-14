package c5;

import b5.i;
import b5.s;
import b5.w;
import b5.x;
import c5.h;
import com.google.android.gms.actions.SearchIntents;
import com.urbanairship.json.matchers.VersionMatcher;
import f5.c;
import f5.g;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okio.e;
import okio.f;
import okio.h;
import org.jetbrains.annotations.NotNull;
import sk.r;

@Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \r2\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\u000e"}, d2 = {"Lc5/b;", "Lc5/i;", "Lb5/s$a;", "D", "Lb5/f;", "apolloRequest", "Lc5/h;", "a", "", "Ljava/lang/String;", "serverUrl", "<init>", "(Ljava/lang/String;)V", "b", "apollo-api"}, k = 1, mv = {1, 5, 1})
public final class b implements i {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f8519b = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f8520a;

    @Metadata(bv = {}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b#\u0010$J@\u0010\r\u001a\u00020\u0004\"\b\b\u0000\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002JN\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00120\u0011\"\b\b\u0000\u0010\u0003*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004H\u0002JD\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0011\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002J\u001e\u0010\u0017\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0011J8\u0010\u0019\u001a\u00020\u0018\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004J,\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aR\u0014\u0010\u001d\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0014\u0010 \u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0014\u0010!\u001a\u00020\u00048\u0006XT¢\u0006\u0006\n\u0004\b!\u0010\u001eR\u0014\u0010\"\u001a\u00020\u00048\u0006XT¢\u0006\u0006\n\u0004\b\"\u0010\u001e¨\u0006%"}, d2 = {"Lc5/b$a;", "", "Lb5/s$a;", "D", "", "serverUrl", "Lb5/s;", "operation", "Lb5/i;", "customScalarAdapters", "", "sendApqExtensions", "sendDocument", "d", "Lf5/g;", "writer", "query", "", "Lb5/x;", "h", "autoPersistQueries", "f", "parameters", "c", "Lc5/d;", "e", "Lb5/f;", "apolloRequest", "g", "HEADER_ACCEPT_NAME", "Ljava/lang/String;", "HEADER_ACCEPT_VALUE_DEFER", "HEADER_ACCEPT_VALUE_MULTIPART", "HEADER_APOLLO_OPERATION_ID", "HEADER_APOLLO_OPERATION_NAME", "<init>", "()V", "apollo-api"}, k = 1, mv = {1, 5, 1})
    public static final class a {

        @Metadata(bv = {}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u001a\u0010\n\u001a\u00020\u00068\u0016XD¢\u0006\f\n\u0004\b\u0005\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0010\u001a\u00020\u000b8\u0016X\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"c5/b$a$a", "Lc5/d;", "Lokio/f;", "bufferedSink", "", "a", "", "Ljava/lang/String;", "getContentType", "()Ljava/lang/String;", "contentType", "", "b", "J", "getContentLength", "()J", "contentLength", "apollo-api"}, k = 1, mv = {1, 5, 1})
        /* renamed from: c5.b$a$a  reason: collision with other inner class name */
        public static final class C0126a implements d {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            private final String f8521a = "application/json";

            /* renamed from: b  reason: collision with root package name */
            private final long f8522b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ h f8523c;

            C0126a(h hVar) {
                this.f8523c = hVar;
                this.f8522b = (long) hVar.size();
            }

            public void a(@NotNull f fVar) {
                fVar.O0(this.f8523c);
            }

            public long getContentLength() {
                return this.f8522b;
            }

            @NotNull
            public String getContentType() {
                return this.f8521a;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final <D extends s.a> String d(String str, s<D> sVar, i iVar, boolean z10, boolean z11) {
            return c(str, f(sVar, iVar, z10, z11));
        }

        private final <D extends s.a> Map<String, String> f(s<D> sVar, i iVar, boolean z10, boolean z11) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("operationName", sVar.name());
            e eVar = new e();
            g5.a aVar = new g5.a(new c(eVar, (String) null));
            aVar.f();
            sVar.a(aVar, iVar);
            aVar.j();
            if (aVar.d().isEmpty()) {
                linkedHashMap.put("variables", eVar.h0());
                if (z11) {
                    linkedHashMap.put(SearchIntents.EXTRA_QUERY, sVar.c());
                }
                if (z10) {
                    e eVar2 = new e();
                    c cVar = new c(eVar2, (String) null);
                    cVar.f();
                    cVar.i0("persistedQuery");
                    cVar.f();
                    cVar.i0(VersionMatcher.ALTERNATE_VERSION_KEY).s(1);
                    cVar.i0("sha256Hash").s0(sVar.id());
                    cVar.j();
                    cVar.j();
                    linkedHashMap.put("extensions", eVar2.h0());
                }
                return linkedHashMap;
            }
            throw new IllegalStateException("FileUpload and Http GET are not supported at the same time".toString());
        }

        /* access modifiers changed from: private */
        public final <D extends s.a> Map<String, x> h(g gVar, s<D> sVar, i iVar, boolean z10, String str) {
            gVar.f();
            gVar.i0("operationName");
            gVar.s0(sVar.name());
            gVar.i0("variables");
            g5.a aVar = new g5.a(gVar);
            aVar.f();
            sVar.a(aVar, iVar);
            aVar.j();
            Map<String, x> d10 = aVar.d();
            if (str != null) {
                gVar.i0(SearchIntents.EXTRA_QUERY);
                gVar.s0(str);
            }
            if (z10) {
                gVar.i0("extensions");
                gVar.f();
                gVar.i0("persistedQuery");
                gVar.f();
                gVar.i0(VersionMatcher.ALTERNATE_VERSION_KEY).s(1);
                gVar.i0("sha256Hash").s0(sVar.id());
                gVar.j();
                gVar.j();
            }
            gVar.j();
            return d10;
        }

        @NotNull
        public final String c(@NotNull String str, @NotNull Map<String, String> map) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            boolean W = s.W(str, "?", false, 2, (Object) null);
            for (Map.Entry entry : map.entrySet()) {
                if (W) {
                    sb2.append('&');
                } else {
                    W = true;
                    sb2.append('?');
                }
                sb2.append(d5.a.b((String) entry.getKey()));
                sb2.append('=');
                sb2.append(d5.a.b((String) entry.getValue()));
            }
            return sb2.toString();
        }

        @NotNull
        public final <D extends s.a> d e(@NotNull s<D> sVar, @NotNull i iVar, boolean z10, String str) {
            e eVar = new e();
            Map b10 = b.f8519b.h(new c(eVar, (String) null), sVar, iVar, z10, str);
            h F0 = eVar.F0();
            if (b10.isEmpty()) {
                return new C0126a(F0);
            }
            return new k(b10, F0);
        }

        @NotNull
        public final <D extends s.a> Map<String, Object> g(@NotNull b5.f<D> fVar) {
            boolean z10;
            boolean z11;
            String str;
            s<D> f10 = fVar.f();
            Boolean h10 = fVar.h();
            if (h10 != null) {
                z10 = h10.booleanValue();
            } else {
                z10 = false;
            }
            Boolean i10 = fVar.i();
            if (i10 != null) {
                z11 = i10.booleanValue();
            } else {
                z11 = true;
            }
            i iVar = (i) fVar.c().a(i.f8095f);
            if (iVar != null) {
                if (z11) {
                    str = f10.c();
                } else {
                    str = null;
                }
                String str2 = str;
                f5.i iVar2 = new f5.i();
                Map unused = b.f8519b.h(iVar2, f10, iVar, z10, str2);
                return (Map) iVar2.d();
            }
            throw new IllegalStateException("Cannot find a ResponseAdapterCache".toString());
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    /* renamed from: c5.b$b  reason: collision with other inner class name */
    public /* synthetic */ class C0127b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f8524a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                c5.g[] r0 = c5.g.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                c5.g r1 = c5.g.Get     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                c5.g r1 = c5.g.Post     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f8524a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: c5.b.C0127b.<clinit>():void");
        }
    }

    public b(@NotNull String str) {
        this.f8520a = str;
    }

    @NotNull
    public <D extends s.a> h a(@NotNull b5.f<D> fVar) {
        boolean z10;
        boolean z11;
        String str;
        s<D> f10 = fVar.f();
        i iVar = (i) fVar.c().a(i.f8095f);
        if (iVar == null) {
            iVar = i.f8096g;
        }
        i iVar2 = iVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new e("X-APOLLO-OPERATION-ID", f10.id()));
        arrayList.add(new e("X-APOLLO-OPERATION-NAME", f10.name()));
        if (fVar.f() instanceof w) {
            arrayList.add(new e("Accept", "multipart/mixed; boundary=\"graphql\"; subscriptionSpec=1.0, application/json"));
        } else {
            arrayList.add(new e("Accept", "multipart/mixed; deferSpec=20220824, application/json"));
        }
        if (fVar.d() != null) {
            arrayList.addAll(fVar.d());
        }
        Boolean h10 = fVar.h();
        if (h10 != null) {
            z10 = h10.booleanValue();
        } else {
            z10 = false;
        }
        Boolean i10 = fVar.i();
        if (i10 != null) {
            z11 = i10.booleanValue();
        } else {
            z11 = true;
        }
        g e10 = fVar.e();
        if (e10 == null) {
            e10 = g.Post;
        }
        int i11 = C0127b.f8524a[e10.ordinal()];
        if (i11 == 1) {
            return new h.a(g.Get, f8519b.d(this.f8520a, f10, iVar2, z10, z11)).a(arrayList).c();
        }
        if (i11 == 2) {
            if (z11) {
                str = f10.c();
            } else {
                str = null;
            }
            return new h.a(g.Post, this.f8520a).a(arrayList).b(f8519b.e(f10, iVar2, z10, str)).c();
        }
        throw new r();
    }
}
