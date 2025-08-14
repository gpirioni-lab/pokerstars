package b5;

import b5.s;
import b5.s.a;
import c5.e;
import c5.g;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0001\u0005Bm\b\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0010\u0010\u001a\u00060\nj\u0002`\u000b\u0012\u0006\u0010\u0015\u001a\u00020\u0011\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0016\u0012\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c\u0012\b\u0010%\u001a\u0004\u0018\u00010!\u0012\b\u0010'\u001a\u0004\u0018\u00010!\u0012\b\u0010(\u001a\u0004\u0018\u00010!\u0012\b\u0010)\u001a\u0004\u0018\u00010!¢\u0006\u0004\b*\u0010+R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u0010\u001a\u00060\nj\u0002`\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0015\u001a\u00020\u00118\u0016X\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00168\u0016X\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\"\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8\u0016X\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001e\u001a\u0004\b\u0017\u0010\u001fR\u001c\u0010%\u001a\u0004\u0018\u00010!8\u0016X\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010$R\u001c\u0010'\u001a\u0004\u0018\u00010!8\u0016X\u0004¢\u0006\f\n\u0004\b\u000e\u0010\"\u001a\u0004\b&\u0010$R\u001c\u0010(\u001a\u0004\u0018\u00010!8\u0016X\u0004¢\u0006\f\n\u0004\b#\u0010\"\u001a\u0004\b\f\u0010$R\u001c\u0010)\u001a\u0004\u0018\u00010!8\u0016X\u0004¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b\u0005\u0010$¨\u0006,"}, d2 = {"Lb5/f;", "Lb5/s$a;", "D", "", "Lb5/s;", "a", "Lb5/s;", "f", "()Lb5/s;", "operation", "Ljava/util/UUID;", "Lcom/benasher44/uuid/Uuid;", "b", "Ljava/util/UUID;", "g", "()Ljava/util/UUID;", "requestUuid", "Lb5/o;", "c", "Lb5/o;", "()Lb5/o;", "executionContext", "Lc5/g;", "d", "Lc5/g;", "e", "()Lc5/g;", "httpMethod", "", "Lc5/e;", "Ljava/util/List;", "()Ljava/util/List;", "httpHeaders", "", "Ljava/lang/Boolean;", "h", "()Ljava/lang/Boolean;", "sendApqExtensions", "i", "sendDocument", "enableAutoPersistedQueries", "canBeBatched", "<init>", "(Lb5/s;Ljava/util/UUID;Lb5/o;Lc5/g;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "apollo-api"}, k = 1, mv = {1, 5, 1})
public final class f<D extends s.a> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final s<D> f8061a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final UUID f8062b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final o f8063c;

    /* renamed from: d  reason: collision with root package name */
    private final g f8064d;

    /* renamed from: e  reason: collision with root package name */
    private final List<e> f8065e;

    /* renamed from: f  reason: collision with root package name */
    private final Boolean f8066f;

    /* renamed from: g  reason: collision with root package name */
    private final Boolean f8067g;

    /* renamed from: h  reason: collision with root package name */
    private final Boolean f8068h;

    /* renamed from: i  reason: collision with root package name */
    private final Boolean f8069i;

    @Metadata(bv = {}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00000\u0003B\u0015\u0012\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00010\u001f¢\u0006\u0004\b@\u0010AJ\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0016J\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016J\u001f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0012J\u001f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0012J\u001f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0012J\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u001a\u001a\u00020\u0019J\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u001a\u001a\u00020\u0019H\u0016J\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00010\u001dR\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00010\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010 R\u001a\u0010%\u001a\u00060\"j\u0002`#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010$R\"\u0010\u001a\u001a\u00020\u00198\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u0016\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u001b\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010\u0013\u001a\u0004\u0018\u00010\u000f8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b:\u00105\u001a\u0004\b;\u00107\"\u0004\b<\u00109R$\u0010\u0015\u001a\u0004\u0018\u00010\u000f8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b=\u00105\u001a\u0004\b=\u00107\"\u0004\b>\u00109R$\u0010\u0017\u001a\u0004\u0018\u00010\u000f8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b'\u00105\u001a\u0004\b:\u00107\"\u0004\b?\u00109¨\u0006B"}, d2 = {"Lb5/f$a;", "Lb5/s$a;", "D", "", "Lc5/g;", "httpMethod", "o", "", "Lc5/e;", "httpHeaders", "n", "", "name", "value", "b", "", "sendApqExtensions", "p", "(Ljava/lang/Boolean;)Lb5/f$a;", "sendDocument", "q", "enableAutoPersistedQueries", "e", "canBeBatched", "d", "Lb5/o;", "executionContext", "f", "a", "Lb5/f;", "c", "Lb5/s;", "Lb5/s;", "operation", "Ljava/util/UUID;", "Lcom/benasher44/uuid/Uuid;", "Ljava/util/UUID;", "requestUuid", "Lb5/o;", "i", "()Lb5/o;", "t", "(Lb5/o;)V", "Lc5/g;", "k", "()Lc5/g;", "v", "(Lc5/g;)V", "Ljava/util/List;", "j", "()Ljava/util/List;", "u", "(Ljava/util/List;)V", "Ljava/lang/Boolean;", "l", "()Ljava/lang/Boolean;", "w", "(Ljava/lang/Boolean;)V", "g", "m", "x", "h", "s", "r", "<init>", "(Lb5/s;)V", "apollo-api"}, k = 1, mv = {1, 5, 1})
    public static final class a<D extends s.a> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private s<D> f8070a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private UUID f8071b = UUID.randomUUID();
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private o f8072c = o.f8116b;

        /* renamed from: d  reason: collision with root package name */
        private g f8073d;

        /* renamed from: e  reason: collision with root package name */
        private List<e> f8074e;

        /* renamed from: f  reason: collision with root package name */
        private Boolean f8075f;

        /* renamed from: g  reason: collision with root package name */
        private Boolean f8076g;

        /* renamed from: h  reason: collision with root package name */
        private Boolean f8077h;

        /* renamed from: i  reason: collision with root package name */
        private Boolean f8078i;

        public a(@NotNull s<D> sVar) {
            this.f8070a = sVar;
        }

        @NotNull
        public a<D> a(@NotNull o oVar) {
            t(i().b(oVar));
            return this;
        }

        @NotNull
        public a<D> b(@NotNull String str, @NotNull String str2) {
            List<e> j10 = j();
            if (j10 == null) {
                j10 = r.j();
            }
            u(z.D0(j10, new e(str, str2)));
            return this;
        }

        @NotNull
        public final f<D> c() {
            return new f(this.f8070a, this.f8071b, i(), k(), j(), l(), m(), h(), g(), (DefaultConstructorMarker) null);
        }

        @NotNull
        public a<D> d(Boolean bool) {
            r(bool);
            return this;
        }

        @NotNull
        public a<D> e(Boolean bool) {
            s(bool);
            return this;
        }

        @NotNull
        public final a<D> f(@NotNull o oVar) {
            t(oVar);
            return this;
        }

        public Boolean g() {
            return this.f8078i;
        }

        public Boolean h() {
            return this.f8077h;
        }

        @NotNull
        public o i() {
            return this.f8072c;
        }

        public List<e> j() {
            return this.f8074e;
        }

        public g k() {
            return this.f8073d;
        }

        public Boolean l() {
            return this.f8075f;
        }

        public Boolean m() {
            return this.f8076g;
        }

        @NotNull
        public a<D> n(List<e> list) {
            u(list);
            return this;
        }

        @NotNull
        public a<D> o(g gVar) {
            v(gVar);
            return this;
        }

        @NotNull
        public a<D> p(Boolean bool) {
            w(bool);
            return this;
        }

        @NotNull
        public a<D> q(Boolean bool) {
            x(bool);
            return this;
        }

        public void r(Boolean bool) {
            this.f8078i = bool;
        }

        public void s(Boolean bool) {
            this.f8077h = bool;
        }

        public void t(@NotNull o oVar) {
            this.f8072c = oVar;
        }

        public void u(List<e> list) {
            this.f8074e = list;
        }

        public void v(g gVar) {
            this.f8073d = gVar;
        }

        public void w(Boolean bool) {
            this.f8075f = bool;
        }

        public void x(Boolean bool) {
            this.f8076g = bool;
        }
    }

    private f(s<D> sVar, UUID uuid, o oVar, g gVar, List<e> list, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) {
        this.f8061a = sVar;
        this.f8062b = uuid;
        this.f8063c = oVar;
        this.f8064d = gVar;
        this.f8065e = list;
        this.f8066f = bool;
        this.f8067g = bool2;
        this.f8068h = bool3;
        this.f8069i = bool4;
    }

    public /* synthetic */ f(s sVar, UUID uuid, o oVar, g gVar, List list, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, DefaultConstructorMarker defaultConstructorMarker) {
        this(sVar, uuid, oVar, gVar, list, bool, bool2, bool3, bool4);
    }

    public Boolean a() {
        return this.f8069i;
    }

    public Boolean b() {
        return this.f8068h;
    }

    @NotNull
    public o c() {
        return this.f8063c;
    }

    public List<e> d() {
        return this.f8065e;
    }

    public g e() {
        return this.f8064d;
    }

    @NotNull
    public final s<D> f() {
        return this.f8061a;
    }

    @NotNull
    public final UUID g() {
        return this.f8062b;
    }

    public Boolean h() {
        return this.f8066f;
    }

    public Boolean i() {
        return this.f8067g;
    }
}
