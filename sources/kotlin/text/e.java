package kotlin.text;

import java.util.Iterator;
import java.util.List;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import kotlin.collections.c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import kotlin.ranges.IntRange;
import kotlin.text.MatchResult;
import org.jetbrains.annotations.NotNull;

final class e implements MatchResult {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Matcher f43384a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final CharSequence f43385b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final d f43386c = new b(this);

    /* renamed from: d  reason: collision with root package name */
    private List<String> f43387d;

    public static final class a extends c<String> {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ e f43388b;

        a(e eVar) {
            this.f43388b = eVar;
        }

        public int b() {
            return this.f43388b.e().groupCount() + 1;
        }

        public /* bridge */ boolean c(String str) {
            return super.contains(str);
        }

        public final /* bridge */ boolean contains(Object obj) {
            if (!(obj instanceof String)) {
                return false;
            }
            return c((String) obj);
        }

        public /* bridge */ int d(String str) {
            return super.indexOf(str);
        }

        public /* bridge */ int e(String str) {
            return super.lastIndexOf(str);
        }

        public final /* bridge */ int indexOf(Object obj) {
            if (!(obj instanceof String)) {
                return -1;
            }
            return d((String) obj);
        }

        public final /* bridge */ int lastIndexOf(Object obj) {
            if (!(obj instanceof String)) {
                return -1;
            }
            return e((String) obj);
        }

        @NotNull
        public String get(int i10) {
            String group = this.f43388b.e().group(i10);
            return group == null ? "" : group;
        }
    }

    public static final class b extends kotlin.collections.a<MatchGroup> implements d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e f43389a;

        static final class a extends t implements Function1<Integer, MatchGroup> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ b f43390l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(b bVar) {
                super(1);
                this.f43390l = bVar;
            }

            public final MatchGroup b(int i10) {
                return this.f43390l.get(i10);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return b(((Number) obj).intValue());
            }
        }

        b(e eVar) {
            this.f43389a = eVar;
        }

        public int b() {
            return this.f43389a.e().groupCount() + 1;
        }

        public /* bridge */ boolean c(MatchGroup matchGroup) {
            return super.contains(matchGroup);
        }

        public final /* bridge */ boolean contains(Object obj) {
            if (!(obj == null ? true : obj instanceof MatchGroup)) {
                return false;
            }
            return c((MatchGroup) obj);
        }

        public MatchGroup get(int i10) {
            IntRange d10 = f.h(this.f43389a.e(), i10);
            if (d10.getStart().intValue() >= 0) {
                return new MatchGroup(this.f43389a.e().group(i10), d10);
            }
            return null;
        }

        public boolean isEmpty() {
            return false;
        }

        @NotNull
        public Iterator<MatchGroup> iterator() {
            return q.B(z.V(r.k(this)), new a(this)).iterator();
        }
    }

    public e(@NotNull Matcher matcher, @NotNull CharSequence charSequence) {
        this.f43384a = matcher;
        this.f43385b = charSequence;
    }

    /* access modifiers changed from: private */
    public final MatchResult e() {
        return this.f43384a;
    }

    @NotNull
    public MatchResult.b a() {
        return MatchResult.a.a(this);
    }

    @NotNull
    public List<String> b() {
        if (this.f43387d == null) {
            this.f43387d = new a(this);
        }
        return this.f43387d;
    }

    @NotNull
    public d c() {
        return this.f43386c;
    }

    @NotNull
    public IntRange getRange() {
        return f.g(e());
    }

    @NotNull
    public String getValue() {
        return e().group();
    }

    public MatchResult next() {
        int i10;
        int end = e().end();
        if (e().end() == e().start()) {
            i10 = 1;
        } else {
            i10 = 0;
        }
        int i11 = end + i10;
        if (i11 <= this.f43385b.length()) {
            return f.e(this.f43384a.pattern().matcher(this.f43385b), i11, this.f43385b);
        }
        return null;
    }
}
