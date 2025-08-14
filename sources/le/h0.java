package le;

import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.l1;
import com.pokerstars.mf.z2;
import com.pokerstars.mpsrv.UserInfo;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import tf.q;

public final class h0 {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f26881f = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f26882a;

    /* renamed from: b  reason: collision with root package name */
    private final String f26883b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f26884c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f26885d;

    /* renamed from: e  reason: collision with root package name */
    private final int f26886e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final h0 a() {
            return new h0("437288", (String) null, "1254", z2.r("TXTMOB_How_likely_are_you_to_recommen_ELL", l1.c(), (String) null, (String) null, (String) null, (String) null, 60, (Object) null), 0, 16, (DefaultConstructorMarker) null);
        }
    }

    public h0(@NotNull String str, String str2, @NotNull String str3, @NotNull String str4, int i10) {
        this.f26882a = str;
        this.f26883b = str2;
        this.f26884c = str3;
        this.f26885d = str4;
        this.f26886e = i10;
    }

    private final String b() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f26882a);
        sb2.append("X");
        String str = this.f26883b;
        if (str != null) {
            sb2.append(str);
            sb2.append("X");
        }
        sb2.append(this.f26884c);
        sb2.append("X");
        return sb2.toString();
    }

    public final int a() {
        return this.f26886e;
    }

    @NotNull
    public final String c() {
        return this.f26885d;
    }

    @NotNull
    public final Map<String, String> d(int i10) {
        String str;
        MfRAMService R1 = MfRAMService.R1();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("lang", u.B1(f0.D0(), 2));
        String str2 = b() + "9900";
        UserInfo F2 = R1.F2();
        if (F2 == null || (str = F2.getWebId()) == null) {
            str = "";
        }
        linkedHashMap.put(str2, str);
        linkedHashMap.put(b() + "9902", l1.a().toLowerCase(Locale.ROOT));
        linkedHashMap.put(b() + "9905", l1.e());
        linkedHashMap.put(b() + "9901", "mobile");
        linkedHashMap.put(b() + "9920", q.f39874p0.c().o());
        linkedHashMap.put(b() + "9906", String.valueOf(i10));
        if (!MfRAMService.R1().N3().booleanValue()) {
            linkedHashMap.put(b() + "9930", mpsrvConstants.PYRC2LTrue);
        }
        return linkedHashMap;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return Intrinsics.a(this.f26882a, h0Var.f26882a) && Intrinsics.a(this.f26883b, h0Var.f26883b) && Intrinsics.a(this.f26884c, h0Var.f26884c) && Intrinsics.a(this.f26885d, h0Var.f26885d) && this.f26886e == h0Var.f26886e;
    }

    public int hashCode() {
        int hashCode = this.f26882a.hashCode() * 31;
        String str = this.f26883b;
        return ((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f26884c.hashCode()) * 31) + this.f26885d.hashCode()) * 31) + this.f26886e;
    }

    @NotNull
    public String toString() {
        String str = this.f26882a;
        String str2 = this.f26883b;
        String str3 = this.f26884c;
        String str4 = this.f26885d;
        int i10 = this.f26886e;
        return "NpsQuestion(surveyId=" + str + ", groupId=" + str2 + ", questionId=" + str3 + ", text=" + str4 + ", maxScore=" + i10 + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h0(String str, String str2, String str3, String str4, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i11 & 16) != 0 ? 10 : i10);
    }
}
