package le;

import androidx.privacysandbox.ads.adservices.topics.d;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.math.BigInteger;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class d0 {
    @SerializedName("bonusType")
    @NotNull
    @Expose

    /* renamed from: a  reason: collision with root package name */
    private final String f26839a;
    @SerializedName("bonusId")
    @NotNull
    @Expose

    /* renamed from: b  reason: collision with root package name */
    private final BigInteger f26840b;
    @SerializedName("expiryTime")
    @Expose

    /* renamed from: c  reason: collision with root package name */
    private final long f26841c;
    @SerializedName("status")
    @NotNull
    @Expose

    /* renamed from: d  reason: collision with root package name */
    private final a f26842d;
    @SerializedName("gameURL")
    @NotNull
    @Expose

    /* renamed from: e  reason: collision with root package name */
    private final String f26843e;
    @SerializedName("bonusCampaignId")
    @NotNull
    @Expose

    /* renamed from: f  reason: collision with root package name */
    private final BigInteger f26844f;
    @SerializedName("numberOfTickets")
    @Expose

    /* renamed from: g  reason: collision with root package name */
    private final int f26845g;
    @SerializedName("numberOfSpins")
    @Expose

    /* renamed from: h  reason: collision with root package name */
    private final int f26846h;
    @SerializedName("theme")
    @Expose

    /* renamed from: i  reason: collision with root package name */
    private final String f26847i;

    public enum a {
        BONUS_AVAILABLE_TO_PLAY,
        BONUS_PLAYING,
        BONUS_COMPLETED,
        BONUS_EXPIRED_TEMPLATE_COMPLETE,
        BONUS_EXPIRED,
        BONUS_REVOKED_TEMPLATE_ABORT,
        BONUS_REVOKED_TEMPLATE_PAUSE,
        BONUS_REVOKED
    }

    public d0(@NotNull String str, @NotNull BigInteger bigInteger, long j10, @NotNull a aVar, @NotNull String str2, @NotNull BigInteger bigInteger2, int i10, int i11, String str3) {
        this.f26839a = str;
        this.f26840b = bigInteger;
        this.f26841c = j10;
        this.f26842d = aVar;
        this.f26843e = str2;
        this.f26844f = bigInteger2;
        this.f26845g = i10;
        this.f26846h = i11;
        this.f26847i = str3;
    }

    @NotNull
    public final BigInteger a() {
        return this.f26840b;
    }

    @NotNull
    public final BigInteger b() {
        return this.f26844f;
    }

    public final long c() {
        return this.f26841c;
    }

    @NotNull
    public final String d() {
        return this.f26843e;
    }

    public final int e() {
        return this.f26846h;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return Intrinsics.a(this.f26839a, d0Var.f26839a) && Intrinsics.a(this.f26840b, d0Var.f26840b) && this.f26841c == d0Var.f26841c && this.f26842d == d0Var.f26842d && Intrinsics.a(this.f26843e, d0Var.f26843e) && Intrinsics.a(this.f26844f, d0Var.f26844f) && this.f26845g == d0Var.f26845g && this.f26846h == d0Var.f26846h && Intrinsics.a(this.f26847i, d0Var.f26847i);
    }

    @NotNull
    public final a f() {
        return this.f26842d;
    }

    public final String g() {
        return this.f26847i;
    }

    public final int h() {
        return this.f26845g;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((this.f26839a.hashCode() * 31) + this.f26840b.hashCode()) * 31) + d.a(this.f26841c)) * 31) + this.f26842d.hashCode()) * 31) + this.f26843e.hashCode()) * 31) + this.f26844f.hashCode()) * 31) + this.f26845g) * 31) + this.f26846h) * 31;
        String str = this.f26847i;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        String str = this.f26839a;
        BigInteger bigInteger = this.f26840b;
        long j10 = this.f26841c;
        a aVar = this.f26842d;
        String str2 = this.f26843e;
        BigInteger bigInteger2 = this.f26844f;
        int i10 = this.f26845g;
        int i11 = this.f26846h;
        String str3 = this.f26847i;
        return "MfCasinoBonusGame(bonusType=" + str + ", bonusId=" + bigInteger + ", expiryTime=" + j10 + ", status=" + aVar + ", gameURL=" + str2 + ", campaignId=" + bigInteger2 + ", tickets=" + i10 + ", spins=" + i11 + ", themeURL=" + str3 + ")";
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ d0(java.lang.String r15, java.math.BigInteger r16, long r17, le.d0.a r19, java.lang.String r20, java.math.BigInteger r21, int r22, int r23, java.lang.String r24, int r25, kotlin.jvm.internal.DefaultConstructorMarker r26) {
        /*
            r14 = this;
            r0 = r25
            r1 = r0 & 64
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r11 = 0
            goto L_0x000b
        L_0x0009:
            r11 = r22
        L_0x000b:
            r1 = r0 & 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L_0x0011
            r12 = 0
            goto L_0x0013
        L_0x0011:
            r12 = r23
        L_0x0013:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x001a
            r0 = 0
            r13 = r0
            goto L_0x001c
        L_0x001a:
            r13 = r24
        L_0x001c:
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r8 = r19
            r9 = r20
            r10 = r21
            r3.<init>(r4, r5, r6, r8, r9, r10, r11, r12, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: le.d0.<init>(java.lang.String, java.math.BigInteger, long, le.d0$a, java.lang.String, java.math.BigInteger, int, int, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
