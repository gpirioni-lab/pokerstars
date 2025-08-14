package kotlin.text;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.t;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

public final class Regex implements Serializable {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f43356b = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Pattern f43357a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final int b(int i10) {
            return (i10 & 2) != 0 ? i10 | 64 : i10;
        }
    }

    private static final class b implements Serializable {
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public static final a f43358c = new a((DefaultConstructorMarker) null);
        private static final long serialVersionUID = 0;
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f43359a;

        /* renamed from: b  reason: collision with root package name */
        private final int f43360b;

        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public b(@NotNull String str, int i10) {
            this.f43359a = str;
            this.f43360b = i10;
        }

        private final Object readResolve() {
            return new Regex(Pattern.compile(this.f43359a, this.f43360b));
        }
    }

    static final class c extends t implements Function0<MatchResult> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Regex f43361l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ CharSequence f43362m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ int f43363n;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(Regex regex, CharSequence charSequence, int i10) {
            super(0);
            this.f43361l = regex;
            this.f43362m = charSequence;
            this.f43363n = i10;
        }

        /* renamed from: b */
        public final MatchResult invoke() {
            return this.f43361l.b(this.f43362m, this.f43363n);
        }
    }

    /* synthetic */ class d extends p implements Function1<MatchResult, MatchResult> {

        /* renamed from: a  reason: collision with root package name */
        public static final d f43364a = new d();

        d() {
            super(1, MatchResult.class, "next", "next()Lkotlin/text/MatchResult;", 0);
        }

        /* renamed from: j */
        public final MatchResult invoke(@NotNull MatchResult matchResult) {
            return matchResult.next();
        }
    }

    public Regex(@NotNull Pattern pattern) {
        this.f43357a = pattern;
    }

    public static /* synthetic */ MatchResult c(Regex regex, CharSequence charSequence, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return regex.b(charSequence, i10);
    }

    public static /* synthetic */ Sequence e(Regex regex, CharSequence charSequence, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return regex.d(charSequence, i10);
    }

    private final Object writeReplace() {
        return new b(this.f43357a.pattern(), this.f43357a.flags());
    }

    public final boolean a(@NotNull CharSequence charSequence) {
        return this.f43357a.matcher(charSequence).find();
    }

    public final MatchResult b(@NotNull CharSequence charSequence, int i10) {
        return f.e(this.f43357a.matcher(charSequence), i10, charSequence);
    }

    @NotNull
    public final Sequence<MatchResult> d(@NotNull CharSequence charSequence, int i10) {
        if (i10 >= 0 && i10 <= charSequence.length()) {
            return o.k(new c(this, charSequence, i10), d.f43364a);
        }
        throw new IndexOutOfBoundsException("Start index out of bounds: " + i10 + ", input length: " + charSequence.length());
    }

    public final MatchResult f(@NotNull CharSequence charSequence) {
        return f.f(this.f43357a.matcher(charSequence), charSequence);
    }

    public final boolean g(@NotNull CharSequence charSequence) {
        return this.f43357a.matcher(charSequence).matches();
    }

    @NotNull
    public final String h(@NotNull CharSequence charSequence, @NotNull Function1<? super MatchResult, ? extends CharSequence> function1) {
        int i10 = 0;
        MatchResult c10 = c(this, charSequence, 0, 2, (Object) null);
        if (c10 == null) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        StringBuilder sb2 = new StringBuilder(length);
        do {
            sb2.append(charSequence, i10, c10.getRange().getStart().intValue());
            sb2.append((CharSequence) function1.invoke(c10));
            i10 = c10.getRange().c().intValue() + 1;
            c10 = c10.next();
            if (i10 >= length) {
                break;
            }
        } while (c10 != null);
        if (i10 < length) {
            sb2.append(charSequence, i10, length);
        }
        return sb2.toString();
    }

    @NotNull
    public final List<String> i(@NotNull CharSequence charSequence, int i10) {
        s.J0(i10);
        Matcher matcher = this.f43357a.matcher(charSequence);
        if (i10 == 1 || !matcher.find()) {
            return q.e(charSequence.toString());
        }
        int i11 = 10;
        if (i10 > 0) {
            i11 = m.g(i10, 10);
        }
        ArrayList arrayList = new ArrayList(i11);
        int i12 = 0;
        int i13 = i10 - 1;
        do {
            arrayList.add(charSequence.subSequence(i12, matcher.start()).toString());
            i12 = matcher.end();
            if ((i13 >= 0 && arrayList.size() == i13) || !matcher.find()) {
                arrayList.add(charSequence.subSequence(i12, charSequence.length()).toString());
            }
            arrayList.add(charSequence.subSequence(i12, matcher.start()).toString());
            i12 = matcher.end();
            break;
        } while (!matcher.find());
        arrayList.add(charSequence.subSequence(i12, charSequence.length()).toString());
        return arrayList;
    }

    @NotNull
    public final String replace(@NotNull CharSequence charSequence, @NotNull String str) {
        return this.f43357a.matcher(charSequence).replaceAll(str);
    }

    @NotNull
    public String toString() {
        return this.f43357a.toString();
    }

    public Regex(@NotNull String str) {
        this(Pattern.compile(str));
    }

    public Regex(@NotNull String str, @NotNull g gVar) {
        this(Pattern.compile(str, f43356b.b(gVar.getValue())));
    }
}
