package m;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r.a;
import r.c;
import r.d0;
import r.f;
import r.x;
import r.y;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b;\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BÝ\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\u0006\u0010\u001d\u001a\u00020\u0010\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010!J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0010HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0013HÆ\u0003J\t\u0010E\u001a\u00020\u0015HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010K\u001a\u00020\u0005HÆ\u0003J\t\u0010L\u001a\u00020\u001cHÆ\u0003J\t\u0010M\u001a\u00020\u0010HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u001fHÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010V\u001a\u00020\rHÆ\u0003J\u0002\u0010W\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u00102\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010X\u001a\u00020\u00132\b\u0010Y\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010Z\u001a\u00020[HÖ\u0001J\t\u0010\\\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u001d\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010%R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010%R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010%R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010%R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010%R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010%R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010.R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010%R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010%R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010%R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010%R\u0013\u0010 \u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010%R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010%R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010%R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010%R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b?\u0010#¨\u0006]"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;", "", "pcBackgroundColor", "", "vendorListUIProperty", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTVendorListUIProperty;", "filterOnColor", "filterOffColor", "dividerColor", "toggleTrackColor", "toggleThumbOnColor", "toggleThumbOffColor", "confirmMyChoiceProperty", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/ButtonProperty;", "pcButtonTextColor", "vlTitleTextProperty", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/TextProperty;", "pcTextColor", "isGeneralVendorToggleEnabled", "", "searchBarProperty", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/SearchBarProperty;", "iabVendorsTitle", "googleVendorsTitle", "consentLabel", "backButtonColor", "pcButtonColor", "vlPageHeaderTitle", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTPageHeaderProperty;", "allowAllToggleTextProperty", "otPCUIProperty", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTPCUIProperty;", "rightChevronColor", "(Ljava/lang/String;Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTVendorListUIProperty;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/onetrust/otpublishers/headless/UI/UIProperty/ButtonProperty;Ljava/lang/String;Lcom/onetrust/otpublishers/headless/UI/UIProperty/TextProperty;Ljava/lang/String;ZLcom/onetrust/otpublishers/headless/UI/UIProperty/SearchBarProperty;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTPageHeaderProperty;Lcom/onetrust/otpublishers/headless/UI/UIProperty/TextProperty;Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTPCUIProperty;Ljava/lang/String;)V", "getAllowAllToggleTextProperty", "()Lcom/onetrust/otpublishers/headless/UI/UIProperty/TextProperty;", "getBackButtonColor", "()Ljava/lang/String;", "getConfirmMyChoiceProperty", "()Lcom/onetrust/otpublishers/headless/UI/UIProperty/ButtonProperty;", "getConsentLabel", "getDividerColor", "getFilterOffColor", "getFilterOnColor", "getGoogleVendorsTitle", "getIabVendorsTitle", "()Z", "getOtPCUIProperty", "()Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTPCUIProperty;", "getPcBackgroundColor", "getPcButtonColor", "getPcButtonTextColor", "getPcTextColor", "getRightChevronColor", "getSearchBarProperty", "()Lcom/onetrust/otpublishers/headless/UI/UIProperty/SearchBarProperty;", "getToggleThumbOffColor", "getToggleThumbOnColor", "getToggleTrackColor", "getVendorListUIProperty", "()Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTVendorListUIProperty;", "getVlPageHeaderTitle", "()Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTPageHeaderProperty;", "getVlTitleTextProperty", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class k {

    /* renamed from: a  reason: collision with root package name */
    public final String f12203a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final d0 f12204b;

    /* renamed from: c  reason: collision with root package name */
    public final String f12205c;

    /* renamed from: d  reason: collision with root package name */
    public final String f12206d;

    /* renamed from: e  reason: collision with root package name */
    public final String f12207e;

    /* renamed from: f  reason: collision with root package name */
    public final String f12208f;

    /* renamed from: g  reason: collision with root package name */
    public final String f12209g;

    /* renamed from: h  reason: collision with root package name */
    public final String f12210h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public final f f12211i;

    /* renamed from: j  reason: collision with root package name */
    public final String f12212j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public final c f12213k;

    /* renamed from: l  reason: collision with root package name */
    public final String f12214l;

    /* renamed from: m  reason: collision with root package name */
    public final boolean f12215m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public final a f12216n;

    /* renamed from: o  reason: collision with root package name */
    public final String f12217o;

    /* renamed from: p  reason: collision with root package name */
    public final String f12218p;

    /* renamed from: q  reason: collision with root package name */
    public final String f12219q;

    /* renamed from: r  reason: collision with root package name */
    public final String f12220r;

    /* renamed from: s  reason: collision with root package name */
    public final String f12221s;
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    public final y f12222t;
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    public final c f12223u;

    /* renamed from: v  reason: collision with root package name */
    public final x f12224v;

    /* renamed from: w  reason: collision with root package name */
    public final String f12225w;

    public k(String str, @NotNull d0 d0Var, String str2, String str3, String str4, String str5, String str6, String str7, @NotNull f fVar, String str8, @NotNull c cVar, String str9, boolean z10, @NotNull a aVar, String str10, String str11, String str12, String str13, String str14, @NotNull y yVar, @NotNull c cVar2, x xVar, String str15) {
        this.f12203a = str;
        this.f12204b = d0Var;
        this.f12205c = str2;
        this.f12206d = str3;
        this.f12207e = str4;
        this.f12208f = str5;
        this.f12209g = str6;
        this.f12210h = str7;
        this.f12211i = fVar;
        this.f12212j = str8;
        this.f12213k = cVar;
        this.f12214l = str9;
        this.f12215m = z10;
        this.f12216n = aVar;
        this.f12217o = str10;
        this.f12218p = str11;
        this.f12219q = str12;
        this.f12220r = str13;
        this.f12221s = str14;
        this.f12222t = yVar;
        this.f12223u = cVar2;
        this.f12224v = xVar;
        this.f12225w = str15;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.a(this.f12203a, kVar.f12203a) && Intrinsics.a(this.f12204b, kVar.f12204b) && Intrinsics.a(this.f12205c, kVar.f12205c) && Intrinsics.a(this.f12206d, kVar.f12206d) && Intrinsics.a(this.f12207e, kVar.f12207e) && Intrinsics.a(this.f12208f, kVar.f12208f) && Intrinsics.a(this.f12209g, kVar.f12209g) && Intrinsics.a(this.f12210h, kVar.f12210h) && Intrinsics.a(this.f12211i, kVar.f12211i) && Intrinsics.a(this.f12212j, kVar.f12212j) && Intrinsics.a(this.f12213k, kVar.f12213k) && Intrinsics.a(this.f12214l, kVar.f12214l) && this.f12215m == kVar.f12215m && Intrinsics.a(this.f12216n, kVar.f12216n) && Intrinsics.a(this.f12217o, kVar.f12217o) && Intrinsics.a(this.f12218p, kVar.f12218p) && Intrinsics.a(this.f12219q, kVar.f12219q) && Intrinsics.a(this.f12220r, kVar.f12220r) && Intrinsics.a(this.f12221s, kVar.f12221s) && Intrinsics.a(this.f12222t, kVar.f12222t) && Intrinsics.a(this.f12223u, kVar.f12223u) && Intrinsics.a(this.f12224v, kVar.f12224v) && Intrinsics.a(this.f12225w, kVar.f12225w);
    }

    public int hashCode() {
        String str = this.f12203a;
        int i10 = 0;
        int hashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.f12204b.hashCode()) * 31;
        String str2 = this.f12205c;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f12206d;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f12207e;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f12208f;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f12209g;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f12210h;
        int hashCode7 = (((hashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.f12211i.hashCode()) * 31;
        String str8 = this.f12212j;
        int hashCode8 = (((hashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31) + this.f12213k.hashCode()) * 31;
        String str9 = this.f12214l;
        int hashCode9 = (hashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        boolean z10 = this.f12215m;
        if (z10) {
            z10 = true;
        }
        int hashCode10 = (((hashCode9 + (z10 ? 1 : 0)) * 31) + this.f12216n.hashCode()) * 31;
        String str10 = this.f12217o;
        int hashCode11 = (hashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.f12218p;
        int hashCode12 = (hashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.f12219q;
        int hashCode13 = (hashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.f12220r;
        int hashCode14 = (hashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.f12221s;
        int hashCode15 = (((((hashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31) + this.f12222t.hashCode()) * 31) + this.f12223u.hashCode()) * 31;
        x xVar = this.f12224v;
        int hashCode16 = (hashCode15 + (xVar == null ? 0 : xVar.hashCode())) * 31;
        String str15 = this.f12225w;
        if (str15 != null) {
            i10 = str15.hashCode();
        }
        return hashCode16 + i10;
    }

    @NotNull
    public String toString() {
        return "VendorListData(pcBackgroundColor=" + this.f12203a + ", vendorListUIProperty=" + this.f12204b + ", filterOnColor=" + this.f12205c + ", filterOffColor=" + this.f12206d + ", dividerColor=" + this.f12207e + ", toggleTrackColor=" + this.f12208f + ", toggleThumbOnColor=" + this.f12209g + ", toggleThumbOffColor=" + this.f12210h + ", confirmMyChoiceProperty=" + this.f12211i + ", pcButtonTextColor=" + this.f12212j + ", vlTitleTextProperty=" + this.f12213k + ", pcTextColor=" + this.f12214l + ", isGeneralVendorToggleEnabled=" + this.f12215m + ", searchBarProperty=" + this.f12216n + ", iabVendorsTitle=" + this.f12217o + ", googleVendorsTitle=" + this.f12218p + ", consentLabel=" + this.f12219q + ", backButtonColor=" + this.f12220r + ", pcButtonColor=" + this.f12221s + ", vlPageHeaderTitle=" + this.f12222t + ", allowAllToggleTextProperty=" + this.f12223u + ", otPCUIProperty=" + this.f12224v + ", rightChevronColor=" + this.f12225w + ')';
    }
}
