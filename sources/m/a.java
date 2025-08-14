package m;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r.u;
import r.v;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0010\b\n\u0002\b\n\b\b\u0018\u0000 X2\u00020\u0001:\u0001XBÁ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0006\u0012\u0006\u0010\u0011\u001a\u00020\u0006\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0006\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\u0002\u0010\u001bJ\t\u00104\u001a\u00020\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0006HÆ\u0003J\t\u00109\u001a\u00020\u0006HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0006HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0018HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\t\u0010B\u001a\u00020\u0006HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0006HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jï\u0001\u0010I\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÆ\u0001J\u0013\u0010J\u001a\u00020\u00062\b\u0010K\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u000e\u0010L\u001a\u00020\u00032\u0006\u0010M\u001a\u00020\u0003J\t\u0010N\u001a\u00020OHÖ\u0001J\u0006\u0010P\u001a\u00020\u0006J\u0006\u0010Q\u001a\u00020\u0006J\u000e\u0010R\u001a\u00020\u00062\u0006\u0010S\u001a\u00020OJ\u0006\u0010T\u001a\u00020\u0006J\u0006\u0010U\u001a\u00020\u0006J\u0010\u0010V\u001a\u00020\u00062\u0006\u0010S\u001a\u00020OH\u0002J\t\u0010W\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001dR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001dR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b)\u0010(R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001dR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001dR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001dR\u0011\u0010\u0013\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010(R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010\u0010\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b1\u0010(R\u0011\u0010\u0011\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b2\u0010(R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001d¨\u0006Y"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/DataModels/BannerData;", "", "alertMoreInfoText", "", "alertAllowCookiesText", "bannerShowRejectAllButton", "", "bannerRejectAllButtonText", "bannerSettingButtonDisplayLink", "bannerMPButtonColor", "bannerMPButtonTextColor", "textColor", "buttonColor", "buttonTextColor", "backgroundColor", "bannerLinksTextColor", "showBannerAcceptButton", "showBannerCookieSetting", "bannerAdditionalDescPlacement", "isIABEnabled", "iABType", "bannerDPDTitle", "bannerDPDDescription", "otBannerUIProperty", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTBannerUIProperty;", "otGlobalUIProperty", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTGlobalUIProperty;", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTBannerUIProperty;Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTGlobalUIProperty;)V", "getAlertAllowCookiesText", "()Ljava/lang/String;", "getAlertMoreInfoText", "getBackgroundColor", "getBannerAdditionalDescPlacement", "getBannerDPDDescription", "getBannerDPDTitle", "getBannerLinksTextColor", "getBannerMPButtonColor", "getBannerMPButtonTextColor", "getBannerRejectAllButtonText", "getBannerSettingButtonDisplayLink", "()Z", "getBannerShowRejectAllButton", "getButtonColor", "getButtonTextColor", "getIABType", "getOtBannerUIProperty", "()Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTBannerUIProperty;", "getOtGlobalUIProperty", "()Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTGlobalUIProperty;", "getShowBannerAcceptButton", "getShowBannerCookieSetting", "getTextColor", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "getEscapedString", "dpdDesc", "hashCode", "", "isAcceptButtonVisible", "isBannerLinkVisible", "isCookieSettingButtonVisible", "type", "isIABDpdTitleVisible", "isIABFieldsVisible", "isVisible", "toString", "Companion", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final String f12117a;

    /* renamed from: b  reason: collision with root package name */
    public final String f12118b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f12119c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final String f12120d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f12121e;

    /* renamed from: f  reason: collision with root package name */
    public final String f12122f;

    /* renamed from: g  reason: collision with root package name */
    public final String f12123g;

    /* renamed from: h  reason: collision with root package name */
    public final String f12124h;

    /* renamed from: i  reason: collision with root package name */
    public final String f12125i;

    /* renamed from: j  reason: collision with root package name */
    public final String f12126j;

    /* renamed from: k  reason: collision with root package name */
    public final String f12127k;

    /* renamed from: l  reason: collision with root package name */
    public final String f12128l;

    /* renamed from: m  reason: collision with root package name */
    public final boolean f12129m;

    /* renamed from: n  reason: collision with root package name */
    public final boolean f12130n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public final String f12131o;

    /* renamed from: p  reason: collision with root package name */
    public final boolean f12132p;

    /* renamed from: q  reason: collision with root package name */
    public final String f12133q;
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public final String f12134r;
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    public final String f12135s;
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    public final u f12136t;

    /* renamed from: u  reason: collision with root package name */
    public final v f12137u;

    public a(@NotNull String str, String str2, boolean z10, @NotNull String str3, boolean z11, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z12, boolean z13, @NotNull String str11, boolean z14, String str12, @NotNull String str13, @NotNull String str14, @NotNull u uVar, v vVar) {
        this.f12117a = str;
        this.f12118b = str2;
        this.f12119c = z10;
        this.f12120d = str3;
        this.f12121e = z11;
        this.f12122f = str4;
        this.f12123g = str5;
        this.f12124h = str6;
        this.f12125i = str7;
        this.f12126j = str8;
        this.f12127k = str9;
        this.f12128l = str10;
        this.f12129m = z12;
        this.f12130n = z13;
        this.f12131o = str11;
        this.f12132p = z14;
        this.f12133q = str12;
        this.f12134r = str13;
        this.f12135s = str14;
        this.f12136t = uVar;
        this.f12137u = vVar;
    }

    @NotNull
    public final String a(@NotNull String str) {
        return r.L(r.L(r.L(r.L(str, "[", "", false, 4, (Object) null), "]", "", false, 4, (Object) null), "\"", "", false, 4, (Object) null), "\\", "", false, 4, (Object) null);
    }

    public final boolean b() {
        if (this.f12132p) {
            String str = this.f12133q;
            if (!(str == null || str.length() == 0)) {
                return true;
            }
        }
        return false;
    }

    public final boolean c(int i10) {
        if (i10 == 0) {
            return this.f12130n && this.f12121e;
        }
        if (i10 == 1 && this.f12130n && !this.f12121e) {
            return true;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.a(this.f12117a, aVar.f12117a) && Intrinsics.a(this.f12118b, aVar.f12118b) && this.f12119c == aVar.f12119c && Intrinsics.a(this.f12120d, aVar.f12120d) && this.f12121e == aVar.f12121e && Intrinsics.a(this.f12122f, aVar.f12122f) && Intrinsics.a(this.f12123g, aVar.f12123g) && Intrinsics.a(this.f12124h, aVar.f12124h) && Intrinsics.a(this.f12125i, aVar.f12125i) && Intrinsics.a(this.f12126j, aVar.f12126j) && Intrinsics.a(this.f12127k, aVar.f12127k) && Intrinsics.a(this.f12128l, aVar.f12128l) && this.f12129m == aVar.f12129m && this.f12130n == aVar.f12130n && Intrinsics.a(this.f12131o, aVar.f12131o) && this.f12132p == aVar.f12132p && Intrinsics.a(this.f12133q, aVar.f12133q) && Intrinsics.a(this.f12134r, aVar.f12134r) && Intrinsics.a(this.f12135s, aVar.f12135s) && Intrinsics.a(this.f12136t, aVar.f12136t) && Intrinsics.a(this.f12137u, aVar.f12137u);
    }

    public int hashCode() {
        int hashCode = this.f12117a.hashCode() * 31;
        String str = this.f12118b;
        int i10 = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        boolean z10 = this.f12119c;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int hashCode3 = (((hashCode2 + (z10 ? 1 : 0)) * 31) + this.f12120d.hashCode()) * 31;
        boolean z12 = this.f12121e;
        if (z12) {
            z12 = true;
        }
        int i11 = (hashCode3 + (z12 ? 1 : 0)) * 31;
        String str2 = this.f12122f;
        int hashCode4 = (i11 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f12123g;
        int hashCode5 = (hashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f12124h;
        int hashCode6 = (hashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f12125i;
        int hashCode7 = (hashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f12126j;
        int hashCode8 = (hashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f12127k;
        int hashCode9 = (hashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f12128l;
        int hashCode10 = (hashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        boolean z13 = this.f12129m;
        if (z13) {
            z13 = true;
        }
        int i12 = (hashCode10 + (z13 ? 1 : 0)) * 31;
        boolean z14 = this.f12130n;
        if (z14) {
            z14 = true;
        }
        int hashCode11 = (((i12 + (z14 ? 1 : 0)) * 31) + this.f12131o.hashCode()) * 31;
        boolean z15 = this.f12132p;
        if (!z15) {
            z11 = z15;
        }
        int i13 = (hashCode11 + (z11 ? 1 : 0)) * 31;
        String str9 = this.f12133q;
        int hashCode12 = (((((((i13 + (str9 == null ? 0 : str9.hashCode())) * 31) + this.f12134r.hashCode()) * 31) + this.f12135s.hashCode()) * 31) + this.f12136t.hashCode()) * 31;
        v vVar = this.f12137u;
        if (vVar != null) {
            i10 = vVar.hashCode();
        }
        return hashCode12 + i10;
    }

    @NotNull
    public String toString() {
        return "BannerData(alertMoreInfoText=" + this.f12117a + ", alertAllowCookiesText=" + this.f12118b + ", bannerShowRejectAllButton=" + this.f12119c + ", bannerRejectAllButtonText=" + this.f12120d + ", bannerSettingButtonDisplayLink=" + this.f12121e + ", bannerMPButtonColor=" + this.f12122f + ", bannerMPButtonTextColor=" + this.f12123g + ", textColor=" + this.f12124h + ", buttonColor=" + this.f12125i + ", buttonTextColor=" + this.f12126j + ", backgroundColor=" + this.f12127k + ", bannerLinksTextColor=" + this.f12128l + ", showBannerAcceptButton=" + this.f12129m + ", showBannerCookieSetting=" + this.f12130n + ", bannerAdditionalDescPlacement=" + this.f12131o + ", isIABEnabled=" + this.f12132p + ", iABType=" + this.f12133q + ", bannerDPDTitle=" + this.f12134r + ", bannerDPDDescription=" + this.f12135s + ", otBannerUIProperty=" + this.f12136t + ", otGlobalUIProperty=" + this.f12137u + ')';
    }
}
