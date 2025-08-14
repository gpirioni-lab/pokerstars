package m5;

import b5.s;
import b5.t;
import c5.h;
import c5.i;
import c5.j;
import cl.n;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m0;
import m5.e;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00192\u00020\u0001:\u0003\u0016 'B/\b\u0002\u0012\u0006\u0010\u001e\u001a\u00020\u001c\u0012\u0006\u0010$\u001a\u00020\u001f\u0012\f\u0010+\u001a\b\u0012\u0004\u0012\u00020&0%\u0012\u0006\u00101\u001a\u00020,¢\u0006\u0004\b6\u00107J6\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J<\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\f\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J>\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\b\b\u0000\u0010\u0003*\u00020\u0002*\b\u0012\u0004\u0012\u00028\u00000\n2\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J,\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\f\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0016J:\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\f\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u0006J\b\u0010\u001b\u001a\u00020\u001aH\u0016R\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001dR\u0017\u0010$\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020&0%8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u00101\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0018\u00105\u001a\u000602R\u00020\u00008\u0002X\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00068"}, d2 = {"Lm5/g;", "Ll5/a;", "Lb5/s$a;", "D", "Lb5/s;", "operation", "Lb5/i;", "customScalarAdapters", "Lc5/j;", "httpResponse", "Lb5/g;", "k", "Lon/f;", "j", "Ljava/util/UUID;", "Lcom/benasher44/uuid/Uuid;", "requestUuid", "", "millisStart", "l", "Lb5/f;", "request", "a", "Lc5/h;", "httpRequest", "f", "", "dispose", "Lc5/i;", "Lc5/i;", "httpRequestComposer", "Lm5/c;", "b", "Lm5/c;", "g", "()Lm5/c;", "engine", "", "Lm5/e;", "c", "Ljava/util/List;", "i", "()Ljava/util/List;", "interceptors", "", "d", "Z", "h", "()Z", "exposeErrorBody", "Lm5/g$c;", "e", "Lm5/g$c;", "engineInterceptor", "<init>", "(Lc5/i;Lm5/c;Ljava/util/List;Z)V", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
public final class g implements l5.a {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final b f12372f = new b((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final i f12373a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final c f12374b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final List<e> f12375c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f12376d;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final c f12377e;

    @Metadata(bv = {}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\bJ\u0014\u0010\u000e\u001a\u00020\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0006\u0010\u0010\u001a\u00020\u000fR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0015R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u0019¨\u0006\u001c"}, d2 = {"Lm5/g$a;", "", "", "serverUrl", "e", "", "exposeErrorBody", "b", "Lm5/c;", "httpEngine", "c", "", "Lm5/e;", "interceptors", "d", "Lm5/g;", "a", "Lc5/i;", "Lc5/i;", "httpRequestComposer", "Ljava/lang/String;", "Lm5/c;", "engine", "", "Ljava/util/List;", "Z", "<init>", "()V", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private i f12378a;

        /* renamed from: b  reason: collision with root package name */
        private String f12379b;

        /* renamed from: c  reason: collision with root package name */
        private c f12380c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final List<e> f12381d = new ArrayList();

        /* renamed from: e  reason: collision with root package name */
        private boolean f12382e;

        @NotNull
        public final g a() {
            boolean z10;
            i iVar = this.f12378a;
            if (iVar == null || this.f12379b == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                if (iVar == null) {
                    String str = this.f12379b;
                    if (str != null) {
                        iVar = new c5.b(str);
                    } else {
                        iVar = null;
                    }
                    if (iVar == null) {
                        throw new IllegalStateException("No HttpRequestComposer found. Use 'httpRequestComposer' or 'serverUrl'".toString());
                    }
                }
                i iVar2 = iVar;
                c cVar = this.f12380c;
                if (cVar == null) {
                    cVar = new a(0, 1, (DefaultConstructorMarker) null);
                }
                return new g(iVar2, cVar, this.f12381d, this.f12382e, (DefaultConstructorMarker) null);
            }
            throw new IllegalStateException("It is an error to set both 'httpRequestComposer' and 'serverUrl'".toString());
        }

        @NotNull
        public final a b(boolean z10) {
            this.f12382e = z10;
            return this;
        }

        @NotNull
        public final a c(@NotNull c cVar) {
            this.f12380c = cVar;
            return this;
        }

        @NotNull
        public final a d(@NotNull List<? extends e> list) {
            this.f12381d.clear();
            this.f12381d.addAll(list);
            return this;
        }

        @NotNull
        public final a e(@NotNull String str) {
            this.f12379b = str;
            return this;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¨\u0006\t"}, d2 = {"Lm5/g$b;", "", "", "throwable", "Lh5/a;", "b", "<init>", "()V", "a", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
    public static final class b {

        @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lm5/g$b$a;", "", "<init>", "(Ljava/lang/String;I)V", "EMPTY", "PAYLOAD", "OTHER", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
        private enum a {
            EMPTY,
            PAYLOAD,
            OTHER
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final h5.a b(Throwable th2) {
            if (th2 instanceof h5.a) {
                return (h5.a) th2;
            }
            return new h5.d("Failed to parse GraphQL http network response", th2);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ#\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lm5/g$c;", "Lm5/e;", "Lc5/h;", "request", "Lm5/f;", "chain", "Lc5/j;", "a", "(Lc5/h;Lm5/f;Lkotlin/coroutines/d;)Ljava/lang/Object;", "<init>", "(Lm5/g;)V", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
    public final class c implements e {
        public c() {
        }

        public Object a(@NotNull h hVar, @NotNull f fVar, @NotNull kotlin.coroutines.d<? super j> dVar) {
            return g.this.g().a(hVar, dVar);
        }

        public void dispose() {
            e.a.a(this);
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f12384a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                m5.g$b$a[] r0 = m5.g.b.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                m5.g$b$a r1 = m5.g.b.a.EMPTY     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                m5.g$b$a r1 = m5.g.b.a.PAYLOAD     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                m5.g$b$a r1 = m5.g.b.a.OTHER     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f12384a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: m5.g.d.<clinit>():void");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H@"}, d2 = {"Lb5/s$a;", "D", "Lon/g;", "Lb5/g;", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.apollographql.apollo3.network.http.HttpNetworkTransport$execute$1", f = "HttpNetworkTransport.kt", l = {65, 85, 90}, m = "invokeSuspend")
    static final class e extends l implements Function2<on.g<? super b5.g<D>>, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        long f12385q;

        /* renamed from: r  reason: collision with root package name */
        int f12386r;

        /* renamed from: s  reason: collision with root package name */
        private /* synthetic */ Object f12387s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ g f12388t;

        /* renamed from: u  reason: collision with root package name */
        final /* synthetic */ h f12389u;

        /* renamed from: v  reason: collision with root package name */
        final /* synthetic */ b5.f<D> f12390v;

        /* renamed from: w  reason: collision with root package name */
        final /* synthetic */ b5.i f12391w;

        @Metadata(bv = {}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lon/f;", "Lon/g;", "collector", "", "collect", "(Lon/g;Lkotlin/coroutines/d;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 5, 1})
        public static final class a implements on.f<b5.g<D>> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ on.f f12392a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ g f12393b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ b5.f f12394c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ j f12395d;

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ long f12396e;

            @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/d;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 5, 1})
            /* renamed from: m5.g$e$a$a  reason: collision with other inner class name */
            public static final class C0165a<T> implements on.g {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ on.g f12397a;

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ g f12398b;

                /* renamed from: c  reason: collision with root package name */
                final /* synthetic */ b5.f f12399c;

                /* renamed from: d  reason: collision with root package name */
                final /* synthetic */ j f12400d;

                /* renamed from: e  reason: collision with root package name */
                final /* synthetic */ long f12401e;

                @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
                @kotlin.coroutines.jvm.internal.f(c = "com.apollographql.apollo3.network.http.HttpNetworkTransport$execute$1$invokeSuspend$$inlined$map$1$2", f = "HttpNetworkTransport.kt", l = {223}, m = "emit")
                /* renamed from: m5.g$e$a$a$a  reason: collision with other inner class name */
                public static final class C0166a extends kotlin.coroutines.jvm.internal.d {

                    /* renamed from: q  reason: collision with root package name */
                    /* synthetic */ Object f12402q;

                    /* renamed from: r  reason: collision with root package name */
                    int f12403r;

                    /* renamed from: s  reason: collision with root package name */
                    final /* synthetic */ C0165a f12404s;

                    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                    public C0166a(C0165a aVar, kotlin.coroutines.d dVar) {
                        super(dVar);
                        this.f12404s = aVar;
                    }

                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.f12402q = obj;
                        this.f12403r |= Integer.MIN_VALUE;
                        return this.f12404s.emit((Object) null, this);
                    }
                }

                public C0165a(on.g gVar, g gVar2, b5.f fVar, j jVar, long j10) {
                    this.f12397a = gVar;
                    this.f12398b = gVar2;
                    this.f12399c = fVar;
                    this.f12400d = jVar;
                    this.f12401e = j10;
                }

                /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
                /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public final java.lang.Object emit(java.lang.Object r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.d r12) {
                    /*
                        r10 = this;
                        boolean r0 = r12 instanceof m5.g.e.a.C0165a.C0166a
                        if (r0 == 0) goto L_0x0013
                        r0 = r12
                        m5.g$e$a$a$a r0 = (m5.g.e.a.C0165a.C0166a) r0
                        int r1 = r0.f12403r
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L_0x0013
                        int r1 = r1 - r2
                        r0.f12403r = r1
                        goto L_0x0018
                    L_0x0013:
                        m5.g$e$a$a$a r0 = new m5.g$e$a$a$a
                        r0.<init>(r10, r12)
                    L_0x0018:
                        java.lang.Object r12 = r0.f12402q
                        java.lang.Object r1 = vk.d.f()
                        int r2 = r0.f12403r
                        r3 = 1
                        if (r2 == 0) goto L_0x0031
                        if (r2 != r3) goto L_0x0029
                        sk.u.b(r12)
                        goto L_0x0052
                    L_0x0029:
                        java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                        java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                        r11.<init>(r12)
                        throw r11
                    L_0x0031:
                        sk.u.b(r12)
                        on.g r12 = r10.f12397a
                        r5 = r11
                        b5.g r5 = (b5.g) r5
                        m5.g r4 = r10.f12398b
                        b5.f r11 = r10.f12399c
                        java.util.UUID r6 = r11.g()
                        c5.j r7 = r10.f12400d
                        long r8 = r10.f12401e
                        b5.g r11 = r4.l(r5, r6, r7, r8)
                        r0.f12403r = r3
                        java.lang.Object r11 = r12.emit(r11, r0)
                        if (r11 != r1) goto L_0x0052
                        return r1
                    L_0x0052:
                        kotlin.Unit r11 = kotlin.Unit.f39065a
                        return r11
                    */
                    throw new UnsupportedOperationException("Method not decompiled: m5.g.e.a.C0165a.emit(java.lang.Object, kotlin.coroutines.d):java.lang.Object");
                }
            }

            public a(on.f fVar, g gVar, b5.f fVar2, j jVar, long j10) {
                this.f12392a = fVar;
                this.f12393b = gVar;
                this.f12394c = fVar2;
                this.f12395d = jVar;
                this.f12396e = j10;
            }

            public Object collect(@NotNull on.g gVar, @NotNull kotlin.coroutines.d dVar) {
                Object collect = this.f12392a.collect(new C0165a(gVar, this.f12393b, this.f12394c, this.f12395d, this.f12396e), dVar);
                if (collect == d.f()) {
                    return collect;
                }
                return Unit.f39065a;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(g gVar, h hVar, b5.f<D> fVar, b5.i iVar, kotlin.coroutines.d<? super e> dVar) {
            super(2, dVar);
            this.f12388t = gVar;
            this.f12389u = hVar;
            this.f12390v = fVar;
            this.f12391w = iVar;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            e eVar = new e(this.f12388t, this.f12389u, this.f12390v, this.f12391w, dVar);
            eVar.f12387s = obj;
            return eVar;
        }

        public final Object invoke(@NotNull on.g<? super b5.g<D>> gVar, kotlin.coroutines.d<? super Unit> dVar) {
            return ((e) create(gVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v9, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: on.g} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r15) {
            /*
                r14 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r14.f12386r
                r2 = 3
                r3 = 2
                r4 = 0
                r5 = 1
                if (r1 == 0) goto L_0x002a
                if (r1 == r5) goto L_0x0020
                if (r1 == r3) goto L_0x001b
                if (r1 != r2) goto L_0x0013
                goto L_0x001b
            L_0x0013:
                java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r15.<init>(r0)
                throw r15
            L_0x001b:
                sk.u.b(r15)
                goto L_0x0100
            L_0x0020:
                long r6 = r14.f12385q
                java.lang.Object r1 = r14.f12387s
                on.g r1 = (on.g) r1
                sk.u.b(r15)
                goto L_0x005a
            L_0x002a:
                sk.u.b(r15)
                java.lang.Object r15 = r14.f12387s
                r1 = r15
                on.g r1 = (on.g) r1
                long r6 = k5.a.a()
                m5.b r15 = new m5.b
                m5.g r8 = r14.f12388t
                java.util.List r8 = r8.i()
                m5.g r9 = r14.f12388t
                m5.g$c r9 = r9.f12377e
                java.util.List r8 = kotlin.collections.z.D0(r8, r9)
                r15.<init>(r8, r4)
                c5.h r8 = r14.f12389u
                r14.f12387s = r1
                r14.f12385q = r6
                r14.f12386r = r5
                java.lang.Object r15 = r15.a(r8, r14)
                if (r15 != r0) goto L_0x005a
                return r0
            L_0x005a:
                r11 = r6
                c5.j r15 = (c5.j) r15
                int r6 = r15.c()
                r7 = 200(0xc8, float:2.8E-43)
                if (r7 > r6) goto L_0x006a
                r7 = 300(0x12c, float:4.2E-43)
                if (r6 >= r7) goto L_0x006a
                r4 = 1
            L_0x006a:
                r5 = 0
                if (r4 != 0) goto L_0x00b1
                m5.g r0 = r14.f12388t
                boolean r0 = r0.h()
                if (r0 != 0) goto L_0x007f
                okio.g r0 = r15.a()
                if (r0 == 0) goto L_0x0083
                r0.close()
                goto L_0x0083
            L_0x007f:
                okio.g r5 = r15.a()
            L_0x0083:
                r9 = r5
                h5.b r0 = new h5.b
                int r7 = r15.c()
                java.util.List r8 = r15.b()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "Http request failed with status code `"
                r1.append(r2)
                int r15 = r15.c()
                r1.append(r15)
                r15 = 96
                r1.append(r15)
                java.lang.String r10 = r1.toString()
                r11 = 0
                r12 = 16
                r13 = 0
                r6 = r0
                r6.<init>(r7, r8, r9, r10, r11, r12, r13)
                throw r0
            L_0x00b1:
                boolean r4 = j5.h.c(r15)
                if (r4 == 0) goto L_0x00db
                m5.g r2 = r14.f12388t
                b5.f<D> r4 = r14.f12390v
                b5.s r4 = r4.f()
                b5.i r6 = r14.f12391w
                on.f r7 = r2.j(r4, r6, r15)
                m5.g r8 = r14.f12388t
                b5.f<D> r9 = r14.f12390v
                m5.g$e$a r2 = new m5.g$e$a
                r6 = r2
                r10 = r15
                r6.<init>(r7, r8, r9, r10, r11)
                r14.f12387s = r5
                r14.f12386r = r3
                java.lang.Object r15 = on.h.u(r1, r2, r14)
                if (r15 != r0) goto L_0x0100
                return r0
            L_0x00db:
                m5.g r6 = r14.f12388t
                b5.f<D> r3 = r14.f12390v
                b5.s r3 = r3.f()
                b5.i r4 = r14.f12391w
                b5.g r7 = r6.k(r3, r4, r15)
                b5.f<D> r3 = r14.f12390v
                java.util.UUID r8 = r3.g()
                r9 = r15
                r10 = r11
                b5.g r15 = r6.l(r7, r8, r9, r10)
                r14.f12387s = r5
                r14.f12386r = r2
                java.lang.Object r15 = r1.emit(r15, r14)
                if (r15 != r0) goto L_0x0100
                return r0
            L_0x0100:
                kotlin.Unit r15 = kotlin.Unit.f39065a
                return r15
            */
            throw new UnsupportedOperationException("Method not decompiled: m5.g.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lon/f;", "Lon/g;", "collector", "", "collect", "(Lon/g;Lkotlin/coroutines/d;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 5, 1})
    public static final class f implements on.f<b5.g<D>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ on.f f12405a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ s f12406b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ b5.i f12407c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ m0 f12408d;

        @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/d;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 5, 1})
        public static final class a<T> implements on.g {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ on.g f12409a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ s f12410b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ b5.i f12411c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ m0 f12412d;

            @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
            @kotlin.coroutines.jvm.internal.f(c = "com.apollographql.apollo3.network.http.HttpNetworkTransport$multipleResponses$$inlined$mapNotNull$1$2", f = "HttpNetworkTransport.kt", l = {301}, m = "emit")
            /* renamed from: m5.g$f$a$a  reason: collision with other inner class name */
            public static final class C0167a extends kotlin.coroutines.jvm.internal.d {

                /* renamed from: q  reason: collision with root package name */
                /* synthetic */ Object f12413q;

                /* renamed from: r  reason: collision with root package name */
                int f12414r;

                /* renamed from: s  reason: collision with root package name */
                final /* synthetic */ a f12415s;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                public C0167a(a aVar, kotlin.coroutines.d dVar) {
                    super(dVar);
                    this.f12415s = aVar;
                }

                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f12413q = obj;
                    this.f12414r |= Integer.MIN_VALUE;
                    return this.f12415s.emit((Object) null, this);
                }
            }

            public a(on.g gVar, s sVar, b5.i iVar, m0 m0Var) {
                this.f12409a = gVar;
                this.f12410b = sVar;
                this.f12411c = iVar;
                this.f12412d = m0Var;
            }

            /* JADX WARNING: Removed duplicated region for block: B:12:0x0032  */
            /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object emit(java.lang.Object r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.d r9) {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof m5.g.f.a.C0167a
                    if (r0 == 0) goto L_0x0013
                    r0 = r9
                    m5.g$f$a$a r0 = (m5.g.f.a.C0167a) r0
                    int r1 = r0.f12414r
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L_0x0013
                    int r1 = r1 - r2
                    r0.f12414r = r1
                    goto L_0x0018
                L_0x0013:
                    m5.g$f$a$a r0 = new m5.g$f$a$a
                    r0.<init>(r7, r9)
                L_0x0018:
                    java.lang.Object r9 = r0.f12413q
                    java.lang.Object r1 = vk.d.f()
                    int r2 = r0.f12414r
                    r3 = 1
                    if (r2 == 0) goto L_0x0032
                    if (r2 != r3) goto L_0x002a
                    sk.u.b(r9)
                    goto L_0x0123
                L_0x002a:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L_0x0032:
                    sk.u.b(r9)
                    on.g r9 = r7.f12409a
                    okio.g r8 = (okio.g) r8
                    b5.s r2 = r7.f12410b
                    boolean r2 = r2 instanceof b5.w
                    r4 = 0
                    if (r2 == 0) goto L_0x00c3
                    okio.g r2 = r8.peek()
                    f5.f r2 = f5.a.c(r2)
                    r2.f()     // Catch:{ all -> 0x0073 }
                    boolean r5 = r2.hasNext()     // Catch:{ all -> 0x0073 }
                    if (r5 != 0) goto L_0x0054
                    m5.g$b$a r5 = m5.g.b.a.EMPTY     // Catch:{ all -> 0x0073 }
                    goto L_0x0070
                L_0x0054:
                    java.lang.String r5 = r2.nextName()     // Catch:{ all -> 0x0073 }
                    java.lang.String r6 = "payload"
                    boolean r5 = kotlin.jvm.internal.Intrinsics.a(r5, r6)     // Catch:{ all -> 0x0073 }
                    if (r5 == 0) goto L_0x006e
                    f5.f$a r5 = r2.peek()     // Catch:{ all -> 0x0073 }
                    f5.f$a r6 = f5.f.a.NULL     // Catch:{ all -> 0x0073 }
                    if (r5 != r6) goto L_0x006b
                    m5.g$b$a r5 = m5.g.b.a.OTHER     // Catch:{ all -> 0x0073 }
                    goto L_0x0070
                L_0x006b:
                    m5.g$b$a r5 = m5.g.b.a.PAYLOAD     // Catch:{ all -> 0x0073 }
                    goto L_0x0070
                L_0x006e:
                    m5.g$b$a r5 = m5.g.b.a.OTHER     // Catch:{ all -> 0x0073 }
                L_0x0070:
                    r6 = r5
                    r5 = r4
                    goto L_0x0075
                L_0x0073:
                    r5 = move-exception
                    r6 = r4
                L_0x0075:
                    if (r2 == 0) goto L_0x0083
                    r2.close()     // Catch:{ all -> 0x007b }
                    goto L_0x0083
                L_0x007b:
                    r2 = move-exception
                    if (r5 != 0) goto L_0x0080
                    r5 = r2
                    goto L_0x0083
                L_0x0080:
                    sk.f.a(r5, r2)
                L_0x0083:
                    if (r5 != 0) goto L_0x00c2
                    int[] r2 = m5.g.d.f12384a
                    int r5 = r6.ordinal()
                    r2 = r2[r5]
                    if (r2 == r3) goto L_0x0118
                    r4 = 2
                    if (r2 == r4) goto L_0x00af
                    r9 = 3
                    if (r2 == r9) goto L_0x009b
                    sk.r r8 = new sk.r
                    r8.<init>()
                    throw r8
                L_0x009b:
                    f5.f r8 = f5.a.c(r8)
                    java.lang.Object r8 = f5.a.d(r8)
                    h5.h r9 = new h5.h
                    b5.s r0 = r7.f12410b
                    java.lang.String r0 = r0.name()
                    r9.<init>(r0, r8)
                    throw r9
                L_0x00af:
                    f5.f r8 = f5.a.c(r8)
                    r8.f()
                    r8.nextName()
                    b5.s r2 = r7.f12410b
                    b5.i r4 = r7.f12411c
                    b5.g r4 = b5.t.a(r2, r8, r4)
                    goto L_0x0118
                L_0x00c2:
                    throw r5
                L_0x00c3:
                    kotlin.jvm.internal.m0 r2 = r7.f12412d
                    T r5 = r2.f39149a
                    if (r5 != 0) goto L_0x00d0
                    j5.d r5 = new j5.d
                    r5.<init>()
                    r2.f39149a = r5
                L_0x00d0:
                    kotlin.jvm.internal.m0 r2 = r7.f12412d
                    T r2 = r2.f39149a
                    j5.d r2 = (j5.d) r2
                    java.util.Map r8 = r2.g(r8)
                    kotlin.jvm.internal.m0 r2 = r7.f12412d
                    T r2 = r2.f39149a
                    j5.d r2 = (j5.d) r2
                    java.util.Set r2 = r2.c()
                    kotlin.jvm.internal.m0 r5 = r7.f12412d
                    T r5 = r5.f39149a
                    j5.d r5 = (j5.d) r5
                    boolean r5 = r5.b()
                    r5 = r5 ^ r3
                    kotlin.jvm.internal.m0 r6 = r7.f12412d
                    T r6 = r6.f39149a
                    j5.d r6 = (j5.d) r6
                    boolean r6 = r6.d()
                    if (r6 == 0) goto L_0x00fc
                    goto L_0x0118
                L_0x00fc:
                    b5.s r4 = r7.f12410b
                    f5.f r8 = f5.a.b(r8)
                    b5.i r6 = r7.f12411c
                    b5.i r2 = b5.a.a(r6, r2)
                    b5.g r8 = b5.t.a(r4, r8, r2)
                    b5.g$a r8 = r8.b()
                    b5.g$a r8 = r8.e(r5)
                    b5.g r4 = r8.b()
                L_0x0118:
                    if (r4 == 0) goto L_0x0123
                    r0.f12414r = r3
                    java.lang.Object r8 = r9.emit(r4, r0)
                    if (r8 != r1) goto L_0x0123
                    return r1
                L_0x0123:
                    kotlin.Unit r8 = kotlin.Unit.f39065a
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: m5.g.f.a.emit(java.lang.Object, kotlin.coroutines.d):java.lang.Object");
            }
        }

        public f(on.f fVar, s sVar, b5.i iVar, m0 m0Var) {
            this.f12405a = fVar;
            this.f12406b = sVar;
            this.f12407c = iVar;
            this.f12408d = m0Var;
        }

        public Object collect(@NotNull on.g gVar, @NotNull kotlin.coroutines.d dVar) {
            Object collect = this.f12405a.collect(new a(gVar, this.f12406b, this.f12407c, this.f12408d), dVar);
            if (collect == d.f()) {
                return collect;
            }
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0004H@"}, d2 = {"Lb5/s$a;", "D", "Lon/g;", "Lb5/g;", "", "it", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.apollographql.apollo3.network.http.HttpNetworkTransport$multipleResponses$2", f = "HttpNetworkTransport.kt", l = {}, m = "invokeSuspend")
    /* renamed from: m5.g$g  reason: collision with other inner class name */
    static final class C0168g extends l implements n<on.g<? super b5.g<D>>, Throwable, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f12416q;

        /* renamed from: r  reason: collision with root package name */
        /* synthetic */ Object f12417r;

        C0168g(kotlin.coroutines.d<? super C0168g> dVar) {
            super(3, dVar);
        }

        public final Object invoke(@NotNull on.g<? super b5.g<D>> gVar, @NotNull Throwable th2, kotlin.coroutines.d<? super Unit> dVar) {
            C0168g gVar2 = new C0168g(dVar);
            gVar2.f12417r = th2;
            return gVar2.invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f12416q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            u.b(obj);
            throw g.f12372f.b((Throwable) this.f12417r);
        }
    }

    private g(i iVar, c cVar, List<? extends e> list, boolean z10) {
        this.f12373a = iVar;
        this.f12374b = cVar;
        this.f12375c = list;
        this.f12376d = z10;
        this.f12377e = new c();
    }

    public /* synthetic */ g(i iVar, c cVar, List list, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(iVar, cVar, list, z10);
    }

    /* access modifiers changed from: private */
    public final <D extends s.a> on.f<b5.g<D>> j(s<D> sVar, b5.i iVar, j jVar) {
        return on.h.f(new f(j5.h.d(jVar), sVar, iVar, new m0()), new C0168g((kotlin.coroutines.d<? super C0168g>) null));
    }

    /* access modifiers changed from: private */
    public final <D extends s.a> b5.g<D> k(s<D> sVar, b5.i iVar, j jVar) {
        try {
            return t.a(sVar, f5.a.c(jVar.a()), iVar).b().e(true).b();
        } catch (Exception e10) {
            throw f12372f.b(e10);
        }
    }

    /* access modifiers changed from: private */
    public final <D extends s.a> b5.g<D> l(b5.g<D> gVar, UUID uuid, j jVar, long j10) {
        return gVar.b().f(uuid).a(new d(j10, k5.a.a(), jVar.c(), jVar.b())).b();
    }

    @NotNull
    public <D extends s.a> on.f<b5.g<D>> a(@NotNull b5.f<D> fVar) {
        return f(fVar, this.f12373a.a(fVar), (b5.i) fVar.c().a(b5.i.f8095f));
    }

    public void dispose() {
        for (e dispose : this.f12375c) {
            dispose.dispose();
        }
        this.f12374b.dispose();
    }

    @NotNull
    public final <D extends s.a> on.f<b5.g<D>> f(@NotNull b5.f<D> fVar, @NotNull h hVar, @NotNull b5.i iVar) {
        return on.h.z(new e(this, hVar, fVar, iVar, (kotlin.coroutines.d<? super e>) null));
    }

    @NotNull
    public final c g() {
        return this.f12374b;
    }

    public final boolean h() {
        return this.f12376d;
    }

    @NotNull
    public final List<e> i() {
        return this.f12375c;
    }
}
