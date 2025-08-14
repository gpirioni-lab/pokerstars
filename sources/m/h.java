package m;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r.a;
import r.c;
import r.x;
import r.z;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0002\u0010\u0018J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\u000fHÆ\u0003J\t\u00102\u001a\u00020\u000fHÆ\u0003J\t\u00103\u001a\u00020\u0012HÆ\u0003J\t\u00104\u001a\u00020\u000fHÆ\u0003J\t\u00105\u001a\u00020\u0015HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0005HÆ\u0003J»\u0001\u0010?\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÆ\u0001J\u0013\u0010@\u001a\u00020\u00032\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010B\u001a\u00020CHÖ\u0001J\t\u0010D\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0013\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0010\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001aR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001cR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001c¨\u0006E"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKListData;", "", "showSdkDescription", "", "backButtonColor", "", "backgroundColor", "filterOnColor", "filterOffColor", "dividerColor", "toggleThumbColorOn", "toggleThumbColorOff", "toggleTrackColor", "consentLabel", "summaryTitle", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/TextProperty;", "summaryDescription", "searchBarProperty", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/SearchBarProperty;", "allowAllToggleTextProperty", "otSdkListUIProperty", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTSDKListUIProperty;", "otPCUIProperty", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTPCUIProperty;", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/onetrust/otpublishers/headless/UI/UIProperty/TextProperty;Lcom/onetrust/otpublishers/headless/UI/UIProperty/TextProperty;Lcom/onetrust/otpublishers/headless/UI/UIProperty/SearchBarProperty;Lcom/onetrust/otpublishers/headless/UI/UIProperty/TextProperty;Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTSDKListUIProperty;Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTPCUIProperty;)V", "getAllowAllToggleTextProperty", "()Lcom/onetrust/otpublishers/headless/UI/UIProperty/TextProperty;", "getBackButtonColor", "()Ljava/lang/String;", "getBackgroundColor", "getConsentLabel", "getDividerColor", "getFilterOffColor", "getFilterOnColor", "getOtPCUIProperty", "()Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTPCUIProperty;", "getOtSdkListUIProperty", "()Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTSDKListUIProperty;", "getSearchBarProperty", "()Lcom/onetrust/otpublishers/headless/UI/UIProperty/SearchBarProperty;", "getShowSdkDescription", "()Z", "getSummaryDescription", "getSummaryTitle", "getToggleThumbColorOff", "getToggleThumbColorOn", "getToggleTrackColor", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class h {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f12178a;

    /* renamed from: b  reason: collision with root package name */
    public final String f12179b;

    /* renamed from: c  reason: collision with root package name */
    public final String f12180c;

    /* renamed from: d  reason: collision with root package name */
    public final String f12181d;

    /* renamed from: e  reason: collision with root package name */
    public final String f12182e;

    /* renamed from: f  reason: collision with root package name */
    public final String f12183f;

    /* renamed from: g  reason: collision with root package name */
    public final String f12184g;

    /* renamed from: h  reason: collision with root package name */
    public final String f12185h;

    /* renamed from: i  reason: collision with root package name */
    public final String f12186i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public final String f12187j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public final c f12188k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public final c f12189l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public final a f12190m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public final c f12191n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public final z f12192o;

    /* renamed from: p  reason: collision with root package name */
    public final x f12193p;

    public h(boolean z10, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, @NotNull String str9, @NotNull c cVar, @NotNull c cVar2, @NotNull a aVar, @NotNull c cVar3, @NotNull z zVar, x xVar) {
        this.f12178a = z10;
        this.f12179b = str;
        this.f12180c = str2;
        this.f12181d = str3;
        this.f12182e = str4;
        this.f12183f = str5;
        this.f12184g = str6;
        this.f12185h = str7;
        this.f12186i = str8;
        this.f12187j = str9;
        this.f12188k = cVar;
        this.f12189l = cVar2;
        this.f12190m = aVar;
        this.f12191n = cVar3;
        this.f12192o = zVar;
        this.f12193p = xVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f12178a == hVar.f12178a && Intrinsics.a(this.f12179b, hVar.f12179b) && Intrinsics.a(this.f12180c, hVar.f12180c) && Intrinsics.a(this.f12181d, hVar.f12181d) && Intrinsics.a(this.f12182e, hVar.f12182e) && Intrinsics.a(this.f12183f, hVar.f12183f) && Intrinsics.a(this.f12184g, hVar.f12184g) && Intrinsics.a(this.f12185h, hVar.f12185h) && Intrinsics.a(this.f12186i, hVar.f12186i) && Intrinsics.a(this.f12187j, hVar.f12187j) && Intrinsics.a(this.f12188k, hVar.f12188k) && Intrinsics.a(this.f12189l, hVar.f12189l) && Intrinsics.a(this.f12190m, hVar.f12190m) && Intrinsics.a(this.f12191n, hVar.f12191n) && Intrinsics.a(this.f12192o, hVar.f12192o) && Intrinsics.a(this.f12193p, hVar.f12193p);
    }

    public int hashCode() {
        boolean z10 = this.f12178a;
        if (z10) {
            z10 = true;
        }
        int i10 = (z10 ? 1 : 0) * true;
        String str = this.f12179b;
        int i11 = 0;
        int hashCode = (i10 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f12180c;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f12181d;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f12182e;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f12183f;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f12184g;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f12185h;
        int hashCode7 = (hashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f12186i;
        int hashCode8 = (((((((((((((hashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31) + this.f12187j.hashCode()) * 31) + this.f12188k.hashCode()) * 31) + this.f12189l.hashCode()) * 31) + this.f12190m.hashCode()) * 31) + this.f12191n.hashCode()) * 31) + this.f12192o.hashCode()) * 31;
        x xVar = this.f12193p;
        if (xVar != null) {
            i11 = xVar.hashCode();
        }
        return hashCode8 + i11;
    }

    @NotNull
    public String toString() {
        return "SDKListData(showSdkDescription=" + this.f12178a + ", backButtonColor=" + this.f12179b + ", backgroundColor=" + this.f12180c + ", filterOnColor=" + this.f12181d + ", filterOffColor=" + this.f12182e + ", dividerColor=" + this.f12183f + ", toggleThumbColorOn=" + this.f12184g + ", toggleThumbColorOff=" + this.f12185h + ", toggleTrackColor=" + this.f12186i + ", consentLabel=" + this.f12187j + ", summaryTitle=" + this.f12188k + ", summaryDescription=" + this.f12189l + ", searchBarProperty=" + this.f12190m + ", allowAllToggleTextProperty=" + this.f12191n + ", otSdkListUIProperty=" + this.f12192o + ", otPCUIProperty=" + this.f12193p + ')';
    }
}
