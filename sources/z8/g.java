package z8;

import b9.b;
import b9.c;
import b9.d;
import b9.e;
import b9.f;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0004J\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0004J\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004J\u001c\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¨\u0006\u0017"}, d2 = {"Lz8/g;", "", "", "length", "", "d", "f", "e", "", "g", "domain", "c", "url", "b", "Lb9/b;", "resource", "", "Lb9/f;", "sortedSpans", "Lb9/g;", "a", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class g {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final g f18991a = new g();

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "a", "(B)Ljava/lang/CharSequence;"}, k = 3, mv = {1, 6, 0})
    static final class a extends t implements Function1<Byte, CharSequence> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f18992l = new a();

        a() {
            super(1);
        }

        @NotNull
        public final CharSequence a(byte b10) {
            return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).byteValue());
        }
    }

    private g() {
    }

    private final String d(int i10) {
        byte[] bArr = new byte[(i10 / 2)];
        new Random().nextBytes(bArr);
        return m.Y(bArr, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, a.f18992l, 30, (Object) null);
    }

    @NotNull
    public final b9.g a(@NotNull b bVar, @NotNull List<f> list) {
        return new b9.g(q.e(new c(q.e(new e(new d("android.mobile.traces", "1.0.0"), list)), bVar)));
    }

    @NotNull
    public final String b(@NotNull String str) {
        List<String> b10;
        String str2;
        MatchResult c10 = Regex.c(new Regex("(https?://)?([^/]+)"), str, 0, 2, (Object) null);
        System.currentTimeMillis();
        if (c10 == null || (b10 = c10.b()) == null || (str2 = (String) z.k0(b10, 2)) == null) {
            return "";
        }
        return str2;
    }

    public final int c(@NotNull String str) {
        List<String> b10;
        Integer q10;
        Integer num = null;
        MatchResult c10 = Regex.c(new Regex("/(\\d{1,3})"), str, 0, 2, (Object) null);
        if (c10 == null || (b10 = c10.b()) == null) {
            return 0;
        }
        boolean z10 = true;
        String str2 = (String) z.k0(b10, 1);
        if (str2 == null || (q10 = q.q(str2)) == null) {
            return 0;
        }
        int intValue = q10.intValue();
        if (1 > intValue || intValue >= 101) {
            z10 = false;
        }
        if (z10) {
            num = q10;
        }
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @NotNull
    public final String e() {
        return d(16);
    }

    @NotNull
    public final String f() {
        return d(32);
    }

    public final long g() {
        return TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
    }
}
