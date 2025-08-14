package com.sumsub.sns.core.data.model;

import com.sumsub.sns.core.data.model.remote.c;
import com.sumsub.sns.core.data.model.remote.n;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\b\u0018\u00002\u00020\u0001B³\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u000e\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u001f\u001a\u00020\u001a\u0012\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0001\u0018\u00010 \u0012\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0001\u0018\u00010 \u0012\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0001\u0018\u00010 \u0012\u001a\u00100\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020,\u0018\u00010 j\u0004\u0018\u0001`-\u0012\u0014\u00103\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010 \u0012\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u000204\u0018\u00010 \u0012 \u0010:\u001a\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020 \u0018\u00010 \u0012\u001a\u0010?\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0;\u0018\u00010 \u0012 \u0010B\u001a\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020 \u0018\u00010 \u0012\u0014\u0010F\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020C\u0018\u00010 ¢\u0006\u0004\bG\u0010HJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0015\u0010\fR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\n\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\u001f\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR%\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0001\u0018\u00010 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R%\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0001\u0018\u00010 8\u0006¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b'\u0010$R%\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0001\u0018\u00010 8\u0006¢\u0006\f\n\u0004\b)\u0010\"\u001a\u0004\b*\u0010$R+\u00100\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020,\u0018\u00010 j\u0004\u0018\u0001`-8\u0006¢\u0006\f\n\u0004\b.\u0010\"\u001a\u0004\b/\u0010$R%\u00103\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010 8\u0006¢\u0006\f\n\u0004\b1\u0010\"\u001a\u0004\b2\u0010$R%\u00107\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u000204\u0018\u00010 8\u0006¢\u0006\f\n\u0004\b5\u0010\"\u001a\u0004\b6\u0010$R1\u0010:\u001a\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020 \u0018\u00010 8\u0006¢\u0006\f\n\u0004\b8\u0010\"\u001a\u0004\b9\u0010$R+\u0010?\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0;\u0018\u00010 8\u0006¢\u0006\f\n\u0004\b=\u0010\"\u001a\u0004\b>\u0010$R1\u0010B\u001a\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020 \u0018\u00010 8\u0006¢\u0006\f\n\u0004\b@\u0010\"\u001a\u0004\bA\u0010$R%\u0010F\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020C\u0018\u00010 8\u0006¢\u0006\f\n\u0004\bD\u0010\"\u001a\u0004\bE\u0010$¨\u0006I"}, d2 = {"Lcom/sumsub/sns/core/data/model/e;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "r", "()Ljava/lang/String;", "applicantId", "Lcom/sumsub/sns/core/data/model/FlowType;", "b", "Lcom/sumsub/sns/core/data/model/FlowType;", "x", "()Lcom/sumsub/sns/core/data/model/FlowType;", "flowType", "c", "y", "idDocSetType", "d", "p", "actionId", "Lcom/sumsub/sns/core/data/model/FlowActionType;", "e", "Lcom/sumsub/sns/core/data/model/FlowActionType;", "q", "()Lcom/sumsub/sns/core/data/model/FlowActionType;", "actionType", "", "f", "Ljava/util/Map;", "B", "()Ljava/util/Map;", "sdkDict", "g", "u", "documentsByCountries", "h", "D", "uiConf", "Lcom/sumsub/sns/core/data/model/remote/c;", "Lcom/sumsub/sns/core/data/model/PhoneCountryCodeWithMasks;", "i", "A", "phoneCountryCodeWithMasks", "j", "z", "initMetadata", "Lcom/sumsub/sns/core/data/model/remote/n;", "k", "C", "tinCountryInfo", "l", "t", "countryStates", "", "Lcom/sumsub/sns/core/data/model/j;", "m", "v", "eKycConfig", "n", "s", "countryDependingFields", "Lcom/sumsub/sns/core/data/model/v;", "o", "w", "ekycSources", "<init>", "(Ljava/lang/String;Lcom/sumsub/sns/core/data/model/FlowType;Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/FlowActionType;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f33760a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final FlowType f33761b;

    /* renamed from: c  reason: collision with root package name */
    private final String f33762c;

    /* renamed from: d  reason: collision with root package name */
    private final String f33763d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final FlowActionType f33764e;

    /* renamed from: f  reason: collision with root package name */
    private final Map<String, Object> f33765f;

    /* renamed from: g  reason: collision with root package name */
    private final Map<String, Object> f33766g;

    /* renamed from: h  reason: collision with root package name */
    private final Map<String, Object> f33767h;

    /* renamed from: i  reason: collision with root package name */
    private final Map<String, c> f33768i;

    /* renamed from: j  reason: collision with root package name */
    private final Map<String, String> f33769j;

    /* renamed from: k  reason: collision with root package name */
    private final Map<String, n> f33770k;

    /* renamed from: l  reason: collision with root package name */
    private final Map<String, Map<String, String>> f33771l;

    /* renamed from: m  reason: collision with root package name */
    private final Map<String, List<j>> f33772m;

    /* renamed from: n  reason: collision with root package name */
    private final Map<String, Map<String, String>> f33773n;

    /* renamed from: o  reason: collision with root package name */
    private final Map<String, v> f33774o;

    public e(@NotNull String str, @NotNull FlowType flowType, String str2, String str3, @NotNull FlowActionType flowActionType, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, Map<String, ? extends Object> map3, Map<String, c> map4, Map<String, String> map5, Map<String, n> map6, Map<String, ? extends Map<String, String>> map7, Map<String, ? extends List<j>> map8, Map<String, ? extends Map<String, String>> map9, Map<String, v> map10) {
        this.f33760a = str;
        this.f33761b = flowType;
        this.f33762c = str2;
        this.f33763d = str3;
        this.f33764e = flowActionType;
        this.f33765f = map;
        this.f33766g = map2;
        this.f33767h = map3;
        this.f33768i = map4;
        this.f33769j = map5;
        this.f33770k = map6;
        this.f33771l = map7;
        this.f33772m = map8;
        this.f33773n = map9;
        this.f33774o = map10;
    }

    public final Map<String, c> A() {
        return this.f33768i;
    }

    public final Map<String, Object> B() {
        return this.f33765f;
    }

    public final Map<String, n> C() {
        return this.f33770k;
    }

    public final Map<String, Object> D() {
        return this.f33767h;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.a(this.f33760a, eVar.f33760a) && this.f33761b == eVar.f33761b && Intrinsics.a(this.f33762c, eVar.f33762c) && Intrinsics.a(this.f33763d, eVar.f33763d) && this.f33764e == eVar.f33764e && Intrinsics.a(this.f33765f, eVar.f33765f) && Intrinsics.a(this.f33766g, eVar.f33766g) && Intrinsics.a(this.f33767h, eVar.f33767h) && Intrinsics.a(this.f33768i, eVar.f33768i) && Intrinsics.a(this.f33769j, eVar.f33769j) && Intrinsics.a(this.f33770k, eVar.f33770k) && Intrinsics.a(this.f33771l, eVar.f33771l) && Intrinsics.a(this.f33772m, eVar.f33772m) && Intrinsics.a(this.f33773n, eVar.f33773n) && Intrinsics.a(this.f33774o, eVar.f33774o);
    }

    public int hashCode() {
        int hashCode = ((this.f33760a.hashCode() * 31) + this.f33761b.hashCode()) * 31;
        String str = this.f33762c;
        int i10 = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f33763d;
        int hashCode3 = (((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f33764e.hashCode()) * 31;
        Map<String, Object> map = this.f33765f;
        int hashCode4 = (hashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.f33766g;
        int hashCode5 = (hashCode4 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, Object> map3 = this.f33767h;
        int hashCode6 = (hashCode5 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Map<String, c> map4 = this.f33768i;
        int hashCode7 = (hashCode6 + (map4 == null ? 0 : map4.hashCode())) * 31;
        Map<String, String> map5 = this.f33769j;
        int hashCode8 = (hashCode7 + (map5 == null ? 0 : map5.hashCode())) * 31;
        Map<String, n> map6 = this.f33770k;
        int hashCode9 = (hashCode8 + (map6 == null ? 0 : map6.hashCode())) * 31;
        Map<String, Map<String, String>> map7 = this.f33771l;
        int hashCode10 = (hashCode9 + (map7 == null ? 0 : map7.hashCode())) * 31;
        Map<String, List<j>> map8 = this.f33772m;
        int hashCode11 = (hashCode10 + (map8 == null ? 0 : map8.hashCode())) * 31;
        Map<String, Map<String, String>> map9 = this.f33773n;
        int hashCode12 = (hashCode11 + (map9 == null ? 0 : map9.hashCode())) * 31;
        Map<String, v> map10 = this.f33774o;
        if (map10 != null) {
            i10 = map10.hashCode();
        }
        return hashCode12 + i10;
    }

    public final String p() {
        return this.f33763d;
    }

    @NotNull
    public final FlowActionType q() {
        return this.f33764e;
    }

    @NotNull
    public final String r() {
        return this.f33760a;
    }

    public final Map<String, Map<String, String>> s() {
        return this.f33773n;
    }

    public final Map<String, Map<String, String>> t() {
        return this.f33771l;
    }

    @NotNull
    public String toString() {
        return "AppConfig(applicantId=" + this.f33760a + ", flowType=" + this.f33761b + ", idDocSetType=" + this.f33762c + ", actionId=" + this.f33763d + ", actionType=" + this.f33764e + ", sdkDict=" + this.f33765f + ", documentsByCountries=" + this.f33766g + ", uiConf=" + this.f33767h + ", phoneCountryCodeWithMasks=" + this.f33768i + ", initMetadata=" + this.f33769j + ", tinCountryInfo=" + this.f33770k + ", countryStates=" + this.f33771l + ", eKycConfig=" + this.f33772m + ", countryDependingFields=" + this.f33773n + ", ekycSources=" + this.f33774o + ')';
    }

    public final Map<String, Object> u() {
        return this.f33766g;
    }

    public final Map<String, List<j>> v() {
        return this.f33772m;
    }

    public final Map<String, v> w() {
        return this.f33774o;
    }

    @NotNull
    public final FlowType x() {
        return this.f33761b;
    }

    public final String y() {
        return this.f33762c;
    }

    public final Map<String, String> z() {
        return this.f33769j;
    }
}
